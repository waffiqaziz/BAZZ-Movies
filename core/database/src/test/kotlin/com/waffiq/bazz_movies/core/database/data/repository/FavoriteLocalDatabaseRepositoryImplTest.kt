package com.waffiq.bazz_movies.core.database.data.repository

import app.cash.turbine.test
import com.waffiq.bazz_movies.core.common.Constants.MOVIE_MEDIA_TYPE
import com.waffiq.bazz_movies.core.database.data.datasource.FavoriteLocalDataSource
import com.waffiq.bazz_movies.core.database.testutils.DummyData.favoriteMovie
import com.waffiq.bazz_movies.core.database.testutils.DummyData.favoriteMovieEntity
import com.waffiq.bazz_movies.core.database.testutils.DummyData.favoriteTvEntity
import com.waffiq.bazz_movies.core.database.testutils.DummyData.watchlistMovieEntity
import com.waffiq.bazz_movies.core.database.testutils.DummyData.watchlistTvEntity
import com.waffiq.bazz_movies.core.database.utils.DbResult
import com.waffiq.bazz_movies.core.database.utils.FavoriteMapper.toFavoriteEntity
import com.waffiq.bazz_movies.core.model.local.Favorite
import com.waffiq.bazz_movies.core.test.MainDispatcherRule
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.every
import io.mockk.mockk
import junit.framework.TestCase.assertEquals
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Rule
import org.junit.Test

class FavoriteLocalDatabaseRepositoryImplTest {

  private lateinit var repository: FavoriteLocalDatabaseRepositoryImpl
  private val localDataSource: FavoriteLocalDataSource = mockk()

  @get:Rule
  val mainDispatcherRule = MainDispatcherRule()

  @Before
  fun setUp() {
    every { localDataSource.getFavoriteMovies } returns flowOf(emptyList())
    every { localDataSource.getFavoriteTv } returns flowOf(emptyList())
    every { localDataSource.getWatchlistMovies } returns flowOf(emptyList())
    every { localDataSource.getWatchlistTv } returns flowOf(emptyList())
    repository = FavoriteLocalDatabaseRepositoryImpl(localDataSource)
  }

  private fun assertTvEquals(result: List<Favorite>) {
    assertEquals(1, result.size)
    assertEquals(103, result[0].mediaId)
    assertEquals("tv", result[0].mediaType)
    assertEquals("Show1", result[0].title)
    assertEquals(28, result[0].genreIds.first())
  }

  private fun assertMovieEquals(result: List<Favorite>) {
    assertEquals(1, result.size)
    assertEquals(101, result[0].mediaId)
    assertEquals(MOVIE_MEDIA_TYPE, result[0].mediaType)
    assertEquals("Movie1", result[0].title)
  }

  @Test
  fun watchlistTvFromDB_whenSuccessful_returnTransformedDataCorrectly() =
    runTest {
      val watchlistEntities = listOf(watchlistTvEntity)

      every { localDataSource.getWatchlistTv } returns flowOf(watchlistEntities)

      repository = FavoriteLocalDatabaseRepositoryImpl(localDataSource)

      repository.watchlistTvFromDB.test {
        val result = awaitItem()
        assertTvEquals(result)
        assertTrue(result[0].isFavorite)
        assertTrue(result[0].isWatchlist)
        cancelAndIgnoreRemainingEvents()
      }
    }

  @Test
  fun favoriteTvFromDB_whenSuccessful_returnTransformedDataCorrectly() =
    runTest {
      val favoriteEntities = listOf(favoriteTvEntity.copy(isFavorite = true, isWatchlist = false))

      every { localDataSource.getFavoriteTv } returns flowOf(favoriteEntities)

      repository = FavoriteLocalDatabaseRepositoryImpl(localDataSource)

      repository.favoriteTvFromDB.test {
        val result = awaitItem()
        assertTvEquals(result)
        assertEquals(true, result[0].isFavorite)
        assertEquals(false, result[0].isWatchlist)
        cancelAndIgnoreRemainingEvents()
      }
    }

  @Test
  fun favoriteMoviesFromDB_whenSuccessful_transformsDataCorrectly() =
    runTest {
      val favoriteEntities =
        listOf(favoriteMovieEntity.copy(isFavorite = true, isWatchlist = false))

      every { localDataSource.getFavoriteMovies } returns flowOf(favoriteEntities)

      repository = FavoriteLocalDatabaseRepositoryImpl(localDataSource)

      repository.favoriteMoviesFromDB.test {
        val result = awaitItem()
        assertMovieEquals(result)
        assertEquals(true, result[0].isFavorite)
        assertEquals(false, result[0].isWatchlist)
        cancelAndIgnoreRemainingEvents()
      }
    }

  @Test
  fun watchlistMovieFromDB_whenSuccessful_returnTransformedDataCorrectly() =
    runTest {
      val watchlistEntities = listOf(watchlistMovieEntity)

      every { localDataSource.getWatchlistMovies } returns flowOf(watchlistEntities)

      repository = FavoriteLocalDatabaseRepositoryImpl(localDataSource)

      repository.watchlistMovieFromDB.test {
        val result = awaitItem()
        assertMovieEquals(result)
        assertTrue(result[0].isFavorite)
        assertTrue(result[0].isWatchlist)
        cancelAndIgnoreRemainingEvents()
      }
    }

  @Test
  fun insertToDB_whenSuccessful_returnsSuccessDbResult() =
    runTest {
      coEvery { localDataSource.insert(favoriteMovie.toFavoriteEntity()) } returns
        DbResult.Success(1)
      val result = repository.insertToDB(favoriteMovie)
      assertTrue(result is DbResult.Success)
      assertEquals(1, (result as DbResult.Success).data)

      coVerify { localDataSource.insert(favoriteMovie.toFavoriteEntity()) }
    }

  @Test
  fun deleteFromDB_whenSuccessful_returnSuccessResult() =
    runTest {
      coEvery { localDataSource.deleteItemFromDB(101, MOVIE_MEDIA_TYPE) } returns
        DbResult.Success(1)

      val result = repository.deleteFromDB(favoriteMovie.mediaId, favoriteMovie.mediaType)

      assertTrue(result is DbResult.Success)
      assertEquals(1, (result as DbResult.Success).data)
      coVerify { localDataSource.deleteItemFromDB(101, MOVIE_MEDIA_TYPE) }
    }

  @Test
  fun deleteAll_whenSuccessful_returnSuccessResult() =
    runTest {
      coEvery { localDataSource.deleteAll() } returns DbResult.Success(5)

      val result = repository.deleteAll()

      assertTrue(result is DbResult.Success)
      assertEquals(5, (result as DbResult.Success).data)
      coVerify { localDataSource.deleteAll() }
    }

  @Test
  fun getByMedia_whenSuccessful_returnFavorite() =
    runTest {
      coEvery { localDataSource.getByMedia(101, MOVIE_MEDIA_TYPE) } returns favoriteMovieEntity

      val result = repository.getByMedia(101, MOVIE_MEDIA_TYPE)

      assertEquals(favoriteMovie, result)
      coVerify { localDataSource.getByMedia(101, MOVIE_MEDIA_TYPE) }
    }

  @Test
  fun getByMedia_whenUnsuccessful_returnNull() =
    runTest {
      coEvery { localDataSource.getByMedia(101, MOVIE_MEDIA_TYPE) } returns null

      val result = repository.getByMedia(101, MOVIE_MEDIA_TYPE)

      assertNull(result)
      coVerify { localDataSource.getByMedia(101, MOVIE_MEDIA_TYPE) }
    }

  @Test
  fun update_whenSuccessful_handlesAddCaseCorrectly() =
    runTest {
      stubSuccessResult()

      val result = repository.update(
        fav = favoriteMovie.copy(isFavorite = true, isWatchlist = true),
      )
      assertResultSuccess(result)
    }

  private fun stubSuccessResult() {
    coEvery { localDataSource.update(any()) } returns DbResult.Success(Unit)
  }

  private fun assertResultSuccess(result: DbResult<*>) {
    assertTrue(result is DbResult.Success)
    coVerify { localDataSource.update(any()) }
  }
}
