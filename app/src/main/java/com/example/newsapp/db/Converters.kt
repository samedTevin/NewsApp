package com.example.newsapp.db

import androidx.room.TypeConverter
import com.example.newsapp.models.Source

class Converters {

    @TypeConverter
    fun fromSource(source: Source): String{ // converts Source object to String. Will be used when storing a source in the database.
        return source.name // We don't really require ID
    }

    @TypeConverter
    fun toSource(name: String): Source { // converts name String into Source object. Will be used when retrieving a source from the database.
        return Source(name, name) // no used id so we have mentioned name twice
    }
}