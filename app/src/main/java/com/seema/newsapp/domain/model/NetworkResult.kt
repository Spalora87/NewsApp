package com.seema.newsapp.domain.model

/**
 * The compiler knows exactly how many subclasses exist
 * all subclasses of NetworkResult must be defined in the same file.
 */
sealed class NetworkResult <out T>{
    data class Success<out T>(val data: T) : NetworkResult<T>()
    data class Error(val message: String, val code: Int? = null) : NetworkResult<Nothing>()
    //Since "Loading" has no unique data (no message, no articles), we don't need a new instance of it every time.
    object Loading : NetworkResult<Nothing>()


}