package com.example.newsapp.db

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.newsapp.models.Article

@Dao //Data Access Object
interface ArticleDAO {

    @Insert(onConflict = OnConflictStrategy.REPLACE) // onConflict means if there is a conflict like if same time key already exist in the table, then the old will be replaced with the new one
    suspend fun upsert(article : Article) : Long

    @Query("SELECT * FROM articles")
    fun getAllArticles() : LiveData<List<Article>>

    @Delete
    suspend fun deleteArticle(article: Article)
}