package com.example.contact_app

import android.annotation.SuppressLint
import android.content.Context
import android.graphics.drawable.Icon
import android.net.Uri
import android.os.Bundle
import android.provider.ContactsContract
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.activity.viewModels
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import coil.compose.rememberAsyncImagePainter
import androidx.room.Room
import com.example.contact_app.model.ContactRepository
import com.example.contact_app.model.Database.ContactDatabase
import com.example.contact_app.model.Entity.contacts
import com.example.contact_app.ui.theme.Contact_AppTheme
import com.example.contact_app.ui.theme.GreenJC
import com.example.contact_app.uii.AddContactScreen
import com.example.contact_app.uii.ContactDetailScreen
import com.example.contact_app.uii.ContactListScreen
import com.example.contact_app.uii.EditContactScreen
import com.example.contact_app.viewmodel.ContactViewModelFactory
import com.example.contact_app.viewmodel.ContactViewmodel
import java.io.File
import java.io.FileOutputStream
import java.io.OutputStream
import kotlin.contracts.contract

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val database =Room.databaseBuilder(applicationContext,
            ContactDatabase::class.java,"contact_database").build()

        val repository= ContactRepository(database.contactDao())
        val viewmodel: ContactViewmodel by viewModels { ContactViewModelFactory(repository) }
        setContent {

            val navController=rememberNavController()
            NavHost(navController=navController, startDestination = "contactList") {
                composable("contactList") {
                    ContactListScreen(viewmodel,navController)
                }
                composable("addContact") {
                    AddContactScreen(viewmodel,navController)
                }
                composable ("contactDetails/{contactId}"){ backStackEntry ->
                    val contactId = backStackEntry.arguments?.getString("contactId")?.toInt()
                    val contact=viewmodel.allContacts.observeAsState(initial = emptyList()).value.find { it.id == contactId }
                contact?.let { ContactDetailScreen(it,viewmodel,navController) }
                }
                composable ("editContact/{contactId}"){ backStackEntry ->
                    val contactId = backStackEntry.arguments?.getString("contactId")?.toInt()
                    val contact=viewmodel.allContacts.observeAsState(initial = emptyList()).value.find { it.id == contactId }
                    contact?.let { EditContactScreen(it,viewmodel,navController) }
                }



                }
            }



        }
    }


fun copyUriToInternalStorage(context: Context, uri : Uri, fileName:String):String?{
    val file= File(context.filesDir, fileName)
    return try{
        context.contentResolver.openInputStream(uri)?.use { inputStream ->
            FileOutputStream(file).use { outputStream ->
                inputStream.copyTo(outputStream)
            }
        }
        file.absolutePath
    }catch (e: Exception){
        e.printStackTrace()
        null
    }
    }