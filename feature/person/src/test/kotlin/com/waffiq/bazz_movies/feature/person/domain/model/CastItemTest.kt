package com.waffiq.bazz_movies.feature.person.domain.model

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Test

class CastItemTest {

  @Test
  fun castItem_withNullValue_returnsDefaultValue() {
    val castItem = CastItem()

    assertNull(castItem.firstAirDate)
    assertNull(castItem.overview)
    assertNull(castItem.originalLanguage)
    assertEquals(0, castItem.episodeCount)
    assertNull(castItem.listGenreIds)
    assertNull(castItem.posterPath)
    assertNull(castItem.listOriginCountry)
    assertNull(castItem.backdropPath)
    assertNull(castItem.character)
    assertNull(castItem.creditId)
    assertEquals("movie", castItem.mediaType)
    assertNull(castItem.originalName)
    assertEquals(0.0, castItem.popularity, 0.0001)
    assertEquals(0f, castItem.voteAverage)
    assertNull(castItem.name)
    assertEquals(0, castItem.id)
    assertFalse(castItem.adult)
    assertEquals(0, castItem.voteCount)
    assertNull(castItem.originalTitle)
    assertFalse(castItem.video)
    assertNull(castItem.title)
    assertNull(castItem.releaseDate)
    assertEquals(0, castItem.order)
  }
}
