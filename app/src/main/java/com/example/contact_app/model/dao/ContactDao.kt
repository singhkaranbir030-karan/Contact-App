package com.example.contact_app.model.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.example.contact_app.model.Entity.contacts
import kotlinx.coroutines.flow.Flow


@Dao
interface ContactDao {
    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insert(contact: contacts)

    @Update
    suspend fun update(contact: contacts)

    @Delete
    suspend fun delete(contact: contacts)

    @Query("SELECT * FROM contacts ")
    fun getAllContacts(): Flow<List<contacts>>

}