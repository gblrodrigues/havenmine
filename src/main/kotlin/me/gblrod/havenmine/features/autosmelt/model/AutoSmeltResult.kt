package me.gblrod.havenmine.features.autosmelt.model

import org.bukkit.Material

sealed interface AutoSmeltResult {
    data class Success(
        val convertedStacks: Int,
        val convertedItems: Map<Material, Int>
    ) : AutoSmeltResult {
        val totalItems: Int get() = convertedItems.values.sum()
    }

    data object NothingToConvert : AutoSmeltResult
    data object InsufficientSpace : AutoSmeltResult
}