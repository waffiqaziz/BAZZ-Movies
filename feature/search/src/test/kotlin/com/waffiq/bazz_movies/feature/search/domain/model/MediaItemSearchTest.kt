package com.waffiq.bazz_movies.feature.search.domain.model

import junit.framework.TestCase.assertEquals
import junit.framework.TestCase.assertFalse
import junit.framework.TestCase.assertNull
import org.junit.Test

class MediaItemSearchTest {

  @Test
  fun mediaItemSearch_withNullValue_returnDefaultValue() {
    val resultsItemSearch = MultiSearchItem(id = 1)

    assertEquals("movie", resultsItemSearch.mediaType)
    assertNull(resultsItemSearch.listKnownFor)
    assertNull(resultsItemSearch.knownForDepartment)
    assertEquals(0.0, resultsItemSearch.popularity)
    assertNull(resultsItemSearch.name)
    assertNull(resultsItemSearch.profilePath)
    assertEquals(1, resultsItemSearch.id)
    assertFalse(resultsItemSearch.adult)
    assertNull(resultsItemSearch.overview)
    assertNull(resultsItemSearch.originalLanguage)
    assertNull(resultsItemSearch.originalTitle)
    assertFalse(resultsItemSearch.video)
    assertNull(resultsItemSearch.title)
    assertNull(resultsItemSearch.listGenreIds)
    assertNull(resultsItemSearch.posterPath)
    assertNull(resultsItemSearch.backdropPath)
    assertNull(resultsItemSearch.releaseDate)
    assertEquals(0.0, resultsItemSearch.voteAverage)
    assertEquals(0.0, resultsItemSearch.voteCount)
    assertNull(resultsItemSearch.firstAirDate)
    assertNull(resultsItemSearch.listOriginCountry)
    assertNull(resultsItemSearch.originalName)
  }
}
