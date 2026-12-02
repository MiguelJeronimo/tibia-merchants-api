package com.miguel.tibia_merchants_api.config

import com.miguel.tibia_merchants_api.domain.repository.BlessingsRepository
import com.miguel.tibia_merchants_api.domain.repository.CatalogRepository
import com.miguel.tibia_merchants_api.domain.repository.EmbuimentsRepository
import com.miguel.tibia_merchants_api.domain.repository.ItemsRepository
import com.miguel.tibia_merchants_api.domain.repository.NPCRepository
import com.miguel.tibia_merchants_api.domain.repository.SpellsRepository
import com.miguel.tibia_merchants_api.domain.repository.TradeProfilesRepository
import com.miguel.tibia_merchants_api.domain.repository.TradeRepository
import com.miguel.tibia_merchants_api.domain.repository.VocationsRepository
import com.miguel.tibia_merchants_api.domain.usecase.UseCaseBlessings
import com.miguel.tibia_merchants_api.domain.usecase.UseCaseCatalog
import com.miguel.tibia_merchants_api.domain.usecase.UseCaseEmbuiments
import com.miguel.tibia_merchants_api.domain.usecase.UseCaseItems
import com.miguel.tibia_merchants_api.domain.usecase.UseCaseNPC
import com.miguel.tibia_merchants_api.domain.usecase.UseCaseSpells
import com.miguel.tibia_merchants_api.domain.usecase.UseCaseTrade
import com.miguel.tibia_merchants_api.domain.usecase.UseCaseTradeProfiles
import com.miguel.tibia_merchants_api.domain.usecase.UseCaseVocations
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration

/**
 * Use cases live in the domain layer and must not depend on Spring, so they are
 * registered here instead of being annotated with @Service.
 */
@Configuration
class UseCaseConfig {
    @Bean fun useCaseBlessings(repository: BlessingsRepository) = UseCaseBlessings(repository)
    @Bean fun useCaseCatalog(repository: CatalogRepository) = UseCaseCatalog(repository)
    @Bean fun useCaseEmbuiments(repository: EmbuimentsRepository) = UseCaseEmbuiments(repository)
    @Bean fun useCaseItems(repository: ItemsRepository) = UseCaseItems(repository)
    @Bean fun useCaseNPC(repository: NPCRepository) = UseCaseNPC(repository)
    @Bean fun useCaseSpells(repository: SpellsRepository) = UseCaseSpells(repository)
    @Bean fun useCaseVocations(repository: VocationsRepository) = UseCaseVocations(repository)
    @Bean fun useCaseTrade(repository: TradeRepository) = UseCaseTrade(repository)
    @Bean fun useCaseTradeProfiles(repository: TradeProfilesRepository) = UseCaseTradeProfiles(repository)
}
