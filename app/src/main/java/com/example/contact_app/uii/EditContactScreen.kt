package com.example.contact_app.uii

import android.net.Uri
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import coil.compose.rememberAsyncImagePainter
import com.example.contact_app.copyUriToInternalStorage
import com.example.contact_app.model.Entity.contacts
import com.example.contact_app.viewmodel.ContactViewmodel


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EditContactScreen(contact: contacts,viewmodel: ContactViewmodel,navController: NavController){
    val context= LocalContext.current.applicationContext
    var imageUri by remember {
        mutableStateOf(contact.image)
    }
    var name by remember {
        mutableStateOf(contact.name)
    }
    var phoneNumber by remember {
        mutableStateOf(contact.phoneNumber)
    }
    var emial by remember {
        mutableStateOf(contact.email)
    }
    val launcher=rememberLauncherForActivityResult(contract = ActivityResultContracts.GetContent() ) { uri: Uri?->
        uri?.let { newUri->
            val internalPath=copyUriToInternalStorage(context,newUri,"$name.jpg")
            internalPath?.let { path->imageUri=path }
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                modifier = Modifier.height(48.dp),
                title = {
                    Box(
                        modifier = Modifier.fillMaxHeight()
                            .wrapContentHeight(Alignment.CenterVertically)
                    ){
                        Text(text = "Add Contact", fontSize = 18.sp)
                    }
                },
                navigationIcon = {
                    IconButton(onClick ={ Toast.makeText(context,"Add Contact", Toast.LENGTH_SHORT).show()} ) {

                    }
                }
            )
        }
    ) {paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(paddingValues)
                .padding(16.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            imageUri?.let { uri ->
                Image(
                    painter = rememberAsyncImagePainter(uri),
                    contentDescription = null,
                    modifier = Modifier
                        .size(128.dp)
                        .clip(CircleShape),
                    contentScale = ContentScale.Crop
                )
            }
            Spacer(modifier = Modifier.height(12.dp))
            androidx.compose.material3.Button(
                onClick = { launcher.launch("image/*") }
            ) {
                Text(text = "Select Image")
            }
            Spacer(modifier = Modifier.height(12.dp))

            TextField(value = name, onValueChange = {name= it },
                label = {Text(text = "Name")},
                modifier = Modifier.fillMaxWidth()
                    .clip(RoundedCornerShape(8.dp)),
                colors = TextFieldDefaults.colors(
                    focusedContainerColor = Color.White,
                    unfocusedContainerColor = Color.White,
                    focusedTextColor = Color.Black,
                    unfocusedTextColor = Color.Black,

                    ))
            Spacer(modifier = Modifier.height(12.dp))
            TextField(value = phoneNumber, onValueChange = {
                if(it.length <= 10 && it.all{char -> char.isDigit()}){
                    phoneNumber= it
                }
            },
                label = {Text(text = "Phone Number")},
                keyboardOptions = KeyboardOptions(
                    keyboardType = androidx.compose.ui.text.input.KeyboardType.Number
                ),

                modifier = Modifier.fillMaxWidth()
                    .clip(RoundedCornerShape(8.dp)),
                colors = TextFieldDefaults.colors(
                    focusedContainerColor = Color.White,
                    unfocusedContainerColor = Color.White,
                    focusedTextColor = Color.Black,
                    unfocusedTextColor = Color.Black,

                    ))
            Spacer(modifier = Modifier.height(12.dp))
            TextField(value = emial, onValueChange = {emial= it },
                label = {Text(text = "Email")},
                modifier = Modifier.fillMaxWidth()
                    .clip(RoundedCornerShape(8.dp)),
                colors = TextFieldDefaults.colors(
                    focusedContainerColor = Color.White,
                    unfocusedContainerColor = Color.White,
                    focusedTextColor = Color.Black,
                    unfocusedTextColor = Color.Black,

                    ))
            Spacer(modifier = Modifier.height(12.dp))
            Button(onClick = {
                val updateContact= contact.copy(image=imageUri, name = name, phoneNumber = phoneNumber, email = emial)
                viewmodel.updateContact(updateContact)
                navController.navigate("contactList"){
                    popUpTo(0)
                }
            }
            ) {
                Text(text = "Edit Contact")
            }

        }
    }


}

