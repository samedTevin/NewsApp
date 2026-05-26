package com.example.newsapp.util

// sealed class restricts the hierarchy, and it represents the different states that can occur when fetching the data from a remote source
sealed class Resource<T>(
    val data: T? = null,
    val message: String? = null
){
    class Success<T>(data: T): Resource<T>(data)
    class Error<T>(message: String, data: T?=null): Resource<T>(data,message)
    class Loading<T>: Resource<T>()
}