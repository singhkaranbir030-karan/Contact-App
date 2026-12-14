package com.example.contact_app.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.asLiveData
import androidx.lifecycle.viewModelScope
import com.example.contact_app.model.ContactRepository
import com.example.contact_app.model.Entity.contacts
import kotlinx.coroutines.launch

class ContactViewmodel(private val repository: ContactRepository): ViewModel() {

    val allContacts: LiveData<List<contacts>> = repository.allContacts.asLiveData()

    fun addContact(image: String,name: String,phoneNumber: String,email: String){
        viewModelScope.launch {
            val contact= contacts(0, image=image,name=name,phoneNumber=phoneNumber,email=email)
            repository.insert(contact)
        }
    }
    fun updateContact(contact: contacts){
        viewModelScope.launch {
            repository.update(contact)
        }
    }
    fun deleteContact(contact: contacts){
        viewModelScope.launch {
            repository.delete(contact)

        }
    }
    }
class ContactViewModelFactory(private val repository: ContactRepository): ViewModelProvider.Factory{
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(ContactViewmodel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return ContactViewmodel(repository) as T
        }else{
            throw IllegalArgumentException("Unknown ViewModel class")
        }
        }
    }
