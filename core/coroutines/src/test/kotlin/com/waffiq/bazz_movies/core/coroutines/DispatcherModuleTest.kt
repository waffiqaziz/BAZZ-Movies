package com.waffiq.bazz_movies.core.coroutines

import kotlinx.coroutines.Dispatchers
import org.junit.Assert.assertEquals
import org.junit.Test

@Suppress("InjectDispatcher")
class DispatcherModuleTest {

  @Test
  fun provideDefaultDispatcher_whenCalled_returnsDefaultDispatcher() {
    val dispatcher = DispatcherModule.provideDefaultDispatcher()
    assertEquals(dispatcher, Dispatchers.Default)
  }

  @Test
  fun provideIoDispatcher_whenCalled_returnsIoDispatcher() {
    val dispatcher = DispatcherModule.provideIoDispatcher()
    assertEquals(dispatcher, Dispatchers.IO)
  }

  @Test
  fun provideMainDispatcher_whenCalled_returnsMainDispatcher() {
    val dispatcher = DispatcherModule.provideMainDispatcher()
    assertEquals(dispatcher, Dispatchers.Main)
  }
}
