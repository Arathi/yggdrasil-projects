package com.undsf.yggdrasil.server.faker.providers

import io.github.serpro69.kfaker.FakerService
import io.github.serpro69.kfaker.dictionary.YamlCategory
import io.github.serpro69.kfaker.provider.YamlFakeDataProvider
import io.github.serpro69.kfaker.provider.unique.LocalUniqueDataProvider
import io.github.serpro69.kfaker.provider.unique.UniqueProviderDelegate

class MinecraftProvider(fakerService: FakerService): YamlFakeDataProvider<MinecraftProvider>(fakerService) {
    override val yamlCategory: YamlCategory = YamlCategory.GAMES
    override val localUniqueDataProvider: LocalUniqueDataProvider<MinecraftProvider> = LocalUniqueDataProvider()
    override val unique: MinecraftProvider by UniqueProviderDelegate(localUniqueDataProvider, fakerService)

    init {
        fakerService.load(yamlCategory)
    }

    fun minecraft() = resolve("minecraft")
}
