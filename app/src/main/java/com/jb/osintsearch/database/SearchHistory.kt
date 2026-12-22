package com.jb.osintsearch.database

import androidx.room.Entity
import androidx.room.PrimaryKey

/** Запись истории поиска. */
@Entity(tableName = "search_history")
data class SearchHistory(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val query: String,
    val entitiesCount: Int,
    val resultsCount: Int,
    val timestamp: Long = System.currentTimeMillis()
)