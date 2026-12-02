package com.miguel.tibia_merchants_api.config

import com.miguel.tibia_merchants_api.data.remote.trade.TradeApiProperties
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test
import org.springframework.boot.autoconfigure.AutoConfigurations
import org.springframework.boot.autoconfigure.validation.ValidationAutoConfiguration
import org.springframework.boot.context.properties.EnableConfigurationProperties
import org.springframework.boot.test.context.runner.ApplicationContextRunner
import org.springframework.context.annotation.Configuration

class TradePropertiesValidationTest {

    @Configuration
    @EnableConfigurationProperties(TradeApiProperties::class)
    class Config

    private val runner = ApplicationContextRunner()
        .withConfiguration(AutoConfigurations.of(ValidationAutoConfiguration::class.java))
        .withUserConfiguration(Config::class.java)

    @Test
    fun `startup fails with a clear message when url_trade is missing`() {
        runner.withPropertyValues(
            "tibia.trade.image-url=http://img/",
            "tibia.trade.house-image-url=http://house/",
            "tibia.trade.house-screenshot-url=http://screens/"
        ).run { context ->
            assertThat(context).hasFailed()
            assertThat(context.startupFailure).rootCause().hasMessageContaining("url_trade")
        }
    }

    @Test
    fun `binds all urls when present`() {
        runner.withPropertyValues(
            "tibia.trade.base-url=http://trade",
            "tibia.trade.image-url=http://img/",
            "tibia.trade.house-image-url=http://house/",
            "tibia.trade.house-screenshot-url=http://screens/"
        ).run { context ->
            assertThat(context).hasNotFailed()
            assertThat(context.getBean(TradeApiProperties::class.java).baseUrl).isEqualTo("http://trade")
        }
    }
}
