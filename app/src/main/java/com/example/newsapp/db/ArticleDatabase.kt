package com.example.newsapp.db

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.example.newsapp.models.Article

@Database(
    entities = [Article::class], version = 1
)

@TypeConverters(Converters::class) // It is necessary to mention converter class in the database

abstract class ArticleDatabase: RoomDatabase() { // using abstract class for abstract methods

    abstract fun getArticleDao(): ArticleDAO

    companion object{ // static and can be access anywhere in the code using its name

        @Volatile // it ensures that changes made by one thread are immediately visible to other threads
        private var instance: ArticleDatabase? = null

        private val LOCK = Any()

        operator fun invoke(context: Context) = instance ?: synchronized(LOCK){ // singleton object
            instance ?: createDatabase(context).also{
                instance = it
            }
        }

        private fun createDatabase(context: Context) = Room.databaseBuilder(context.applicationContext, ArticleDatabase::class.java,"article_db.db").build()


    }


}