package com.example.contact_app.model.Database

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.contact_app.model.Entity.contacts
import com.example.contact_app.model.dao.ContactDao


@Database(entities = [contacts::class], version = 1, exportSchema = false)
 abstract class ContactDatabase: RoomDatabase() {
    abstract fun contactDao(): ContactDao

}