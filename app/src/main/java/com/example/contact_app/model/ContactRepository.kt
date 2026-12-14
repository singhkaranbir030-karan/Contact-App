package com.example.contact_app.model

import com.example.contact_app.model.Entity.contacts
import com.example.contact_app.model.dao.ContactDao
import kotlinx.coroutines.flow.Flow

class ContactRepository(private  val contactDao: ContactDao) {

    val allContacts: Flow<List<contacts>> = contactDao.getAllContacts()

    suspend fun insert(contact: contacts) {
        contactDao.insert(contact)
    }
    suspend fun  update(contact: contacts) {
        contactDao.update( contact)
    }
    suspend fun delete(contact: contacts) {
        contactDao.delete(contact)
    }

}