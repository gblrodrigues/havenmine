package me.gblrod.havenmine.features.autosmelt.rules

import org.bukkit.Material

internal data class BlockDecomposition(
    val material: Material,
    val itemsPerBlock: Int
)

internal object AutoSmeltRules {
    val blockDecomposition = mapOf(
        Material.COAL_BLOCK to BlockDecomposition(material = Material.COAL, itemsPerBlock = 9),
        Material.IRON_BLOCK to BlockDecomposition(material = Material.IRON_INGOT, itemsPerBlock = 9),
        Material.GOLD_BLOCK to BlockDecomposition(material = Material.GOLD_INGOT, itemsPerBlock = 9),
        Material.DIAMOND_BLOCK to BlockDecomposition(material = Material.DIAMOND, itemsPerBlock = 9),
        Material.EMERALD_BLOCK to BlockDecomposition(material = Material.EMERALD, itemsPerBlock = 9),
        Material.LAPIS_BLOCK to BlockDecomposition(material = Material.LAPIS_LAZULI, itemsPerBlock = 9),
        Material.REDSTONE_BLOCK to BlockDecomposition(material = Material.REDSTONE, itemsPerBlock = 9),
        Material.COPPER_BLOCK to BlockDecomposition(material = Material.COPPER_INGOT, itemsPerBlock = 9),
        Material.NETHERITE_BLOCK to BlockDecomposition(material = Material.NETHERITE_INGOT, itemsPerBlock = 9),
        Material.QUARTZ_BLOCK to BlockDecomposition(material = Material.QUARTZ, itemsPerBlock = 4),
        Material.RAW_IRON_BLOCK to BlockDecomposition(material = Material.RAW_IRON, itemsPerBlock = 9),
        Material.RAW_GOLD_BLOCK to BlockDecomposition(material = Material.RAW_GOLD, itemsPerBlock = 9),
        Material.RAW_COPPER_BLOCK to BlockDecomposition(material = Material.RAW_COPPER, itemsPerBlock = 9)
    )
}