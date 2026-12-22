package com.jb.osintsearch.database

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

/** DAO истории поиска. */
@Dao
interface SearchHistoryDao {
    @Insert
    suspend fun insert(item: SearchHistory)

    @Query("SELECT * FROM search_history ORDER BY timestamp DESC LIMIT 100")
    fun recent(): Flow<List<SearchHistory>>

    @Query("DELETE FROM search_history")
    suspend fun clear()
}