package com.example.lab3mobile

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import android.content.Intent

class RecipeAdapter(private val recipes: List<Recipe>) :
    RecyclerView.Adapter<RecipeAdapter.RecipeViewHolder>() {

    class RecipeViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val imageView: ImageView = itemView.findViewById(R.id.iv_recipe_image)
        val titleTextView: TextView = itemView.findViewById(R.id.tv_recipe_title)
        val descriptionTextView: TextView = itemView.findViewById(R.id.tv_recipe_description)

        val dayTextView: TextView = itemView.findViewById(R.id.tv_recipe_day)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecipeViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_recipe, parent, false)
        return RecipeViewHolder(view)
    }

    override fun getItemCount(): Int = recipes.size

    override fun onBindViewHolder(holder: RecipeViewHolder, position: Int) {
        val recipe = recipes[position]
        val context = holder.itemView.context

        holder.dayTextView.text = context.getString(R.string.day, recipe.day)
        holder.titleTextView.text = recipe.title
        holder.descriptionTextView.text = recipe.shortDescription
        holder.imageView.setImageResource(recipe.imageResId)

        holder.itemView.setOnClickListener {
            val intent = Intent(context, DetailRecipe::class.java)
            intent.putExtra("day", recipe.day)
            intent.putExtra("title", recipe.title)
            intent.putExtra("description", recipe.shortDescription)
            intent.putExtra("imageResId", recipe.imageResId)
            context.startActivity(intent)
        }
    }
}