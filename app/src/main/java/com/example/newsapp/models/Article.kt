package com.example.newsapp.models

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.io.Serializable

@Entity(
    tableName = "articles"
)// Like a database table

data class Article(
    @PrimaryKey(autoGenerate = true)
    var id : Int? = null,
    val author: String,
    val content: String,
    val description: String,
    val publishedAt: String,
    // Source data type is not supported in database so we must convert it to simple ones. We must use TypeConverters
    val source: Source,
    val title: String,
    val url: String,
    val urlToImage: String
): Serializable // process of converting an object into format that can be easily stored or transmitted