package com.miguel.tibia_merchants_api.config

import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.Dispatchers
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration

@Configuration
class CoroutinesConfig {
    /**
     * Dispatcher for blocking work (Jsoup). Injected so tests can swap it for a test dispatcher.
     * destroyMethod is disabled: Spring would otherwise infer close(), which Dispatchers.IO rejects.
     */
    @Bean(destroyMethod = "")
    fun ioDispatcher(): CoroutineDispatcher = Dispatchers.IO
}
