package com.waffiq.bazz_movies.core.database.utils

import com.waffiq.bazz_movies.core.database.utils.LegacyGenreMapper.namesToIdString
import com.waffiq.bazz_movies.core.database.utils.LegacyGenreMapper.namesToIds
import org.junit.Assert.assertEquals
import org.junit.Test

class LegacyGenreMapperTest {

  @Test
  fun namesToIds_validString_retunrsStringOfId() {
    val result = namesToIds("Action, Unknown, \"\", Animation")
    assertEquals(listOf(28, 16), result)
  }

  @Test
  fun namesToIds_empty_retunrsEmpty() {
    val result = namesToIds("")
    assertEquals(result, emptyList<Int>())
  }

  @Test
  fun namesToIdString_validString_retunrsStringOfId() {
    val result = namesToIdString("Action, Adventure, Animation")
    assertEquals("28,12,16", result)
  }

  @Test
  fun namesToIds_numericId_returnsId() {
    val result = namesToIds("28")
    assertEquals(listOf(28), result)
  }
}
