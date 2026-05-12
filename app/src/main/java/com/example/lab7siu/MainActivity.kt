package com.example.lab7siu

import android.content.Intent
import android.os.Bundle
import android.text.TextUtils
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.google.firebase.firestore.FirebaseFirestore
import androidx.compose.material3.ExperimentalMaterial3Api
class MainActivity : ComponentActivity() {
    @OptIn(ExperimentalMaterial3Api::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            Scaffold(
                topBar = {
                    CenterAlignedTopAppBar(
                        title = { Text("Add Course") }
                    )
                }
            ) { padding ->
                FirebaseUI(Modifier.padding(padding))
            }
        }
    }
}

@Composable
fun FirebaseUI(modifier: Modifier) {

    val context = LocalContext.current

    val courseName = remember { mutableStateOf("") }
    val courseDuration = remember { mutableStateOf("") }
    val courseDescription = remember { mutableStateOf("") }

    Column(modifier = modifier.padding(16.dp)) {

        TextField(
            value = courseName.value,
            onValueChange = { courseName.value = it },
            label = { Text("Course Name") }
        )

        Spacer(modifier = Modifier.height(8.dp))

        TextField(
            value = courseDuration.value,
            onValueChange = { courseDuration.value = it },
            label = { Text("Duration") }
        )

        Spacer(modifier = Modifier.height(8.dp))

        TextField(
            value = courseDescription.value,
            onValueChange = { courseDescription.value = it },
            label = { Text("Description") }
        )

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = {
                if (TextUtils.isEmpty(courseName.value)) {
                    Toast.makeText(context, "Enter name", Toast.LENGTH_SHORT).show()
                } else {
                    addDataToFirebase(
                        courseName.value,
                        courseDuration.value,
                        courseDescription.value,
                        context
                    )
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Add Data")
        }

        Spacer(modifier = Modifier.height(10.dp))

        Button(
            onClick = {
                context.startActivity(
                    Intent(context, CourseDetailsActivity::class.java)
                )
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("View Courses")
        }
    }
}

fun addDataToFirebase(
    name: String,
    duration: String,
    description: String,
    context: android.content.Context
) {
    val db = FirebaseFirestore.getInstance()
    val id = db.collection("Courses").document().id

    val course = Course(id, name, duration, description)

    db.collection("Courses").document(id).set(course)
        .addOnSuccessListener {
            Toast.makeText(context, "Added", Toast.LENGTH_SHORT).show()
        }
        .addOnFailureListener {
            Toast.makeText(context, "Fail", Toast.LENGTH_SHORT).show()
        }
}