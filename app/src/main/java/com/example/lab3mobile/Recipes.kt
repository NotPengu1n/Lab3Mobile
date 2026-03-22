package com.example.lab3mobile

import android.content.Context

class Recipes {
    fun getRecipes(context: Context): List<Recipe> {
        val recipes = mutableListOf<Recipe>()

        for (i in 1..30) {
            val titleResId = context.resources.getIdentifier("recipe_${i}_title", "string", context.packageName)
            val shortResId = context.resources.getIdentifier("recipe_${i}_short", "string", context.packageName)
            val imageResId = context.resources.getIdentifier("recipe$i", "drawable", context.packageName)

            recipes.add(
                Recipe(
                    day = i,
                    title = context.getString(titleResId),
                    shortDescription = context.getString(shortResId),
                    imageResId = imageResId
                )
            )
        }

        return recipes
    }
}