package com.example.moviecatalog

import kotlinx.serialization.Serializable

/** Типобезопасные маршруты приложения. */
@Serializable
object HomeRoute

@Serializable
data class DetailRoute(val movieId: Int)

@Serializable
object FavoritesRoute
