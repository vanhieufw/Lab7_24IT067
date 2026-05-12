package com.example.lab7siu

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

class UpdateCourse : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val id = intent.getStringExtra("courseID")
        val name = intent.getStringExtra("name")
        val duration = intent.getStringExtra("duration")
        val desc = intent.getStringExtra("desc")

        setContent {

            val context = LocalContext.current

            val courseName = remember { mutableStateOf(name ?: "") }
            val courseDuration = remember { mutableStateOf(duration ?: "") }
            val courseDescription = remember { mutableStateOf(desc ?: "") }

            Column(modifier = Modifier.padding(16.dp)) {

                TextField(courseName.value, { courseName.value = it })
                TextField(courseDuration.value, { courseDuration.value = it })
                TextField(courseDescription.value, { courseDescription.value = it })

                Spacer(modifier = Modifier.height(16.dp))

                Button(
                    onClick = {
                        if (TextUtils.isEmpty(courseName.value)) {
                            Toast.makeText(context, "Enter name", Toast.LENGTH_SHORT).show()
                        } else {
                            val updated = Course(
                                id,
                                courseName.value,
                                courseDuration.value,
                                courseDescription.value
                            )

                            id?.let {
                                FirebaseFirestore.getInstance()
                                    .collection("Courses")
                                    .document(it)
                                    .set(updated)
                                    .addOnSuccessListener {
                                        Toast.makeText(context, "Updated", Toast.LENGTH_SHORT).show()
                                        finish()
                                    }
                            }
                        }
                    },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Update")
                }
            }
        }
    }
}