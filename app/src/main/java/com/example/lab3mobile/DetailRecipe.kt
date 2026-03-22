package com.example.lab3mobile

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView

class DetailRecipe : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.detail_recipe)

        val day = intent.getIntExtra("day", 0)
        val title = intent.getStringExtra("title") ?: ""
        val description = intent.getStringExtra("description") ?: ""
        val imageResId = intent.getIntExtra("imageResId", 0)

        findViewById<TextView>(R.id.tv_detail_day).text = getString(R.string.day, day)
        findViewById<TextView>(R.id.tv_detail_title).text = title
        findViewById<TextView>(R.id.tv_detail_description).text = description
        findViewById<ImageView>(R.id.iv_detail_image).setImageResource(imageResId)
    }
}