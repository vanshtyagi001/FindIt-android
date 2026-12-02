package com.vanshtyagi.findit.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Transaction
import kotlinx.coroutines.flow.Flow

@Dao
interface ItemDao {

    @Query("SELECT * FROM items ORDER BY id DESC")
    fun observeAllItems(): Flow<List<ItemEntity>>

    @Query("SELECT * FROM items ORDER BY id DESC LIMIT :limit")
    fun observeRecentItems(limit: Int = 25): Flow<List<ItemEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertAll(items: List<ItemEntity>)

    @Query("DELETE FROM items WHERE id = :itemId")
    suspend fun deleteById(itemId: Int)

    @Query("DELETE FROM items")
    suspend fun clearAll()

    @Transaction
    suspend fun replaceAll(items: List<ItemEntity>) {
        clearAll()
        if (items.isNotEmpty()) {
            upsertAll(items)
        }
    }
}
