package com.waffiq.bazz_movies.core.database.utils

import com.waffiq.bazz_movies.core.database.data.model.FavoriteEntity
import com.waffiq.bazz_movies.core.database.utils.FavoriteMapper.toFavorite
import com.waffiq.bazz_movies.core.database.utils.FavoriteMapper.toFavoriteEntity
import com.waffiq.bazz_movies.core.model.local.Favorite
import com.waffiq.bazz_movies.core.model.media.MediaItem
import org.junit.Assert.assertEquals
import org.junit.Test

class FavoriteMapperTest {
  private val mediaItem1 = MediaItem(
    firstAirDate = "firstAirData",
    overview = "overview",
    originalLanguage = "originalLanguage",
    listGenreIds = listOf(28, 12),
    posterPath = "posterPath",
    backdropPath = "backdropPath",
    mediaType = "tv",
    originalName = "originalName",
    popularity = 90.0,
    voteAverage = 65f,
    name = "name",
    id = 436719,
    adult = false,
    voteCount = 43691,
    originalTitle = "originalTitle",
    video = false,
    title = "title",
    releaseDate = "releaseDate",
    originCountry = listOf("indonesian"),
  )

  @Test
  fun toFavorite_withValidAllTrueValues_returnsFavorite() {
    // test case 1: valid data
    val favorite1 = mediaItem1.toFavorite(isFavorite = true, isWatchlist = true)
    assertEquals(0, favorite1.id)
    assertEquals(436719, favorite1.mediaId)
    assertEquals("tv", favorite1.mediaType)
    assertEquals("name", favorite1.title)
    assertEquals("releaseDate", favorite1.releaseDate)
    assertEquals(65f, favorite1.rating)
    assertEquals("backdropPath", favorite1.backDrop)
    assertEquals("posterPath", favorite1.poster)
    assertEquals(28, favorite1.genreIds.first())
    assertEquals("Different value", 90.0, favorite1.popularity, 0.0)
    assertEquals("overview", favorite1.overview)
    assertEquals(true, favorite1.isFavorite)
    assertEquals(true, favorite1.isWatchlist)

    // test case 2: title using originalName, release date using firstAirDate, popularity null,
    // overView null, rating null
    val mediaItem2 = MediaItem(
      originalName = "originalName",
      firstAirDate = "firstAirDate",
      voteAverage = null,
      popularity = null,
    )
    val favorite2 = mediaItem2.toFavorite(isFavorite = false, isWatchlist = false)
    assertEquals("originalName", favorite2.title)
    assertEquals("firstAirDate", favorite2.releaseDate)
    assertEquals(0.0f, favorite2.rating)
    assertEquals("Different value", 0.0, favorite2.popularity, 0.0)
    assertEquals("N/A", favorite2.overview)

    // test case 3: title using title, release date null
    val mediaItem3 = MediaItem(title = "title")
    val favorite3 = mediaItem3.toFavorite(isFavorite = false, isWatchlist = false)
    assertEquals("title", favorite3.title)
    assertEquals("N/A", favorite3.releaseDate)

    // test case 4: title using originalTitle
    val mediaItem4 = MediaItem(originalTitle = "originalTitle")
    val favorite4 = mediaItem4.toFavorite(isFavorite = false, isWatchlist = false)
    assertEquals("originalTitle", favorite4.title)

    // test case 5: title null
    val mediaItem = MediaItem()
    val favorite5 = mediaItem.toFavorite(isFavorite = false, isWatchlist = false)
    assertEquals("N/A", favorite5.title)
  }

  @Test
  fun toFavoriteEntity_withFavoriteIsTrue_ReturnsFavoriteEntity() {
    val favorite = Favorite(
      id = 1,
      mediaId = 1,
      mediaType = "movie",
      genreIds = listOf(28),
      backDrop = "backDrop",
      poster = "poster",
      overview = "overview",
      title = "title",
      releaseDate = "releaseDate",
      popularity = 1234.0,
      rating = 90.0f,
      isFavorite = false,
      isWatchlist = true,
      lastUpdated = 987,
    )
    val favoriteEntity = favorite.toFavoriteEntity()
    assertEquals(1, favoriteEntity.id)
    assertEquals(1, favoriteEntity.mediaId)
    assertEquals("movie", favoriteEntity.mediaType)
    assertEquals(28, favoriteEntity.genreIds.first())
    assertEquals("backDrop", favoriteEntity.backDrop)
    assertEquals("poster", favoriteEntity.poster)
    assertEquals("overview", favoriteEntity.overview)
    assertEquals("title", favoriteEntity.title)
    assertEquals("releaseDate", favoriteEntity.releaseDate)
    assertEquals("Value not same", 1234.0, favoriteEntity.popularity, 0.0)
    assertEquals(90.0f, favoriteEntity.rating)
    assertEquals(false, favoriteEntity.isFavorite)
    assertEquals(true, favoriteEntity.isWatchlist)
  }

  @Test
  fun toFavorite_withFavoriteIsFalse_returnsFavorite() {
    val favoriteEntity = FavoriteEntity(
      id = 2,
      mediaId = 2,
      mediaType = "tv",
      genreIds = listOf(28),
      backDrop = "backDrop",
      poster = "poster",
      overview = "overview",
      title = "title",
      releaseDate = "releaseDate",
      popularity = 65534.0,
      rating = 50.0f,
      isFavorite = true,
      isWatchlist = false,
      lastUpdated = 1433,
    )
    val favorite = favoriteEntity.toFavorite()
    assertEquals(2, favorite.id)
    assertEquals(2, favorite.mediaId)
    assertEquals("tv", favorite.mediaType)
    assertEquals(28, favorite.genreIds.first())
    assertEquals("backDrop", favorite.backDrop)
    assertEquals("poster", favorite.poster)
    assertEquals("overview", favorite.overview)
    assertEquals("title", favorite.title)
    assertEquals("releaseDate", favorite.releaseDate)
    assertEquals("Value not same", 65534.0, favorite.popularity, 0.0)
    assertEquals(50.0f, favorite.rating)
    assertEquals(true, favorite.isFavorite)
    assertEquals(false, favorite.isWatchlist)
    assertEquals(1433, favorite.lastUpdated)
  }
}
