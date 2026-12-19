package me.gblrod.havenmine.features.autosmelt.service

import me.gblrod.havenmine.features.autosmelt.model.AutoSmeltResult
import me.gblrod.havenmine.features.autosmelt.rules.AutoSmeltRules
import org.bukkit.Bukkit
import org.bukkit.Material
import org.bukkit.entity.Player
import org.bukkit.inventory.BlastingRecipe
import org.bukkit.inventory.FurnaceRecipe
import org.bukkit.inventory.ItemStack
import org.bukkit.inventory.Recipe

class AutoSmeltService {
    fun process(player: Player): AutoSmeltResult {
        val playerInventory = player.inventory
        val originalContents = playerInventory.storageContents

        val workingInventory = Bukkit.createInventory(null, originalContents.size).apply {
            contents = Array(originalContents.size) { originalContents[it]?.clone() }
        }

        val smeltingRecipes = getSmeltingRecipes()
        val pendingResults = mutableListOf<ItemStack>()
        val convertedItems = linkedMapOf<Material, Int>()
        var convertedStacks = 0

        originalContents.forEachIndexed { slot, originalItem ->
            val item = originalItem ?: return@forEachIndexed
            val result = convert(item, smeltingRecipes) ?: return@forEachIndexed

            workingInventory.setItem(slot, null)
            pendingResults.add(result)
            convertedItems[result.type] = (convertedItems[result.type] ?: 0) + result.amount
            convertedStacks++
        }

        if (pendingResults.isEmpty()) return AutoSmeltResult.NothingToConvert

        for (result in pendingResults) {
            val leftovers = workingInventory.addItem(result.clone())
            if (leftovers.isNotEmpty()) return AutoSmeltResult.InsufficientSpace
        }

        playerInventory.storageContents = workingInventory.contents

        return AutoSmeltResult.Success(
            convertedStacks = convertedStacks,
            convertedItems = convertedItems.toMap()
        )
    }

    private fun convert(item: ItemStack, recipes: List<Recipe>): ItemStack? {
        val (material, itemsPerBlock) = AutoSmeltRules.blockDecomposition[item.type] ?: return findSmeltingResult(item, recipes)
        val decomposedItem = ItemStack(material, Math.multiplyExact(item.amount, itemsPerBlock))

        return findSmeltingResult(decomposedItem, recipes) ?: decomposedItem
    }

    private fun findSmeltingResult(item: ItemStack, recipes: List<Recipe>): ItemStack? {
        val recipe = recipes.firstOrNull {
            when (it) {
                is FurnaceRecipe -> it.inputChoice.test(item)
                is BlastingRecipe -> it.inputChoice.test(item)
                else -> false
            }
        } ?: return null

        val result = when (recipe) {
            is FurnaceRecipe -> recipe.result.clone()
            is BlastingRecipe -> recipe.result.clone()
            else -> return null
        }

        result.amount = Math.multiplyExact(result.amount, item.amount)
        return result
    }

    private fun getSmeltingRecipes(): List<Recipe> {
        return Bukkit.recipeIterator()
            .asSequence()
            .filter { it is FurnaceRecipe || it is BlastingRecipe }
            .toList()
    }
}