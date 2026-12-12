package com.example.moviecatalog

import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.snapshots.SnapshotStateList

/**
 * Модель фильма каталога.
 */
data class Movie(
    val id: Int,
    val title: String,
    val year: Int,
    val rating: Double,
    val genre: String,
    val description: String
)

/**
 * Репозиторий хранит каталог и избранное. Избранное — наблюдаемое состояние,
 * поэтому экраны автоматически перерисовываются при его изменении.
 */
object MovieRepository {

    val movies = listOf(
        Movie(1, "Интерстеллар", 2014, 8.6, "Фантастика",
            "Путешествие сквозь червоточину в поисках нового дома для человечества."),
        Movie(2, "Начало", 2010, 8.8, "Боевик",
            "Команда проникает в сны, чтобы изменить решения человека."),
        Movie(3, "Зелёная книга", 2018, 8.2, "Драма",
            "Дорожное путешествие пианиста и его водителя по Америке 1960-х."),
        Movie(4, "Паразиты", 2019, 8.5, "Триллер",
            "История двух семей, чья жизнь внезапно пересекается."),
        Movie(5, "Оппенгеймер", 2023, 8.3, "Биография",
            "История создания атомной бомбы и её последствий."),
        Movie(6, "Дюна: Часть вторая", 2024, 8.5, "Фантастика",
            "Пол Атрейдес объединяется с фрименами ради мести заговорщикам."),
        Movie(7, "Джанкшн", 2021, 7.9, "Детектив",
            "Следователь расследует серию загадочных исчезновений в маленьком городе."),
        Movie(8, "Криминальное чтиво", 1994, 8.9, "Криминал",
            "Переплетённые истории наёмных убийц и гангстеров."),
        Movie(9, "Прибытие", 2016, 7.9, "Фантастика",
            "Лингвист пытается понять язык пришельцев, прибывших на Землю."),
        Movie(10, "Тёмный рыцарь", 2008, 9.0, "Боевик",
            "Бэтмен против Джокера: противостояние порядка и хаоса.")
    )

    val favorites: SnapshotStateList<Int> = mutableStateListOf()

    fun getById(id: Int): Movie? = movies.find { it.id == id }

    fun isFavorite(id: Int): Boolean = favorites.contains(id)

    fun toggleFavorite(id: Int) {
        if (isFavorite(id)) favorites.remove(id) else favorites.add(id)
    }
}
