package com.example.lab7siu

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.google.firebase.firestore.FirebaseFirestore

class CourseDetailsActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {

            val courseList = remember { mutableStateListOf<Course>() }

            LaunchedEffect(true) {
                FirebaseFirestore.getInstance()
                    .collection("Courses")
                    .get()
                    .addOnSuccessListener {
                        courseList.clear()
                        for (doc in it) {
                            val course = doc.toObject(Course::class.java)
                            course.courseID = doc.id
                            courseList.add(course)
                        }
                    }
                    .addOnFailureListener {
                        Toast.makeText(this@CourseDetailsActivity, "Error", Toast.LENGTH_SHORT).show()
                    }
            }

            LazyColumn {
                items(courseList) { item ->
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(8.dp),
                        elevation = CardDefaults.cardElevation(6.dp),
                        onClick = {
                            val i = Intent(this@CourseDetailsActivity, UpdateCourse::class.java)
                            i.putExtra("courseID", item.courseID)
                            i.putExtra("name", item.courseName)
                            i.putExtra("duration", item.courseDuration)
                            i.putExtra("desc", item.courseDescription)
                            startActivity(i)
                        }
                    ) {
                        Column(modifier = Modifier.padding(8.dp)) {
                            Text(item.courseName ?: "")
                            Text(item.courseDuration ?: "")
                            Text(item.courseDescription ?: "")
                        }
                    }
                }
            }
        }
    }
}