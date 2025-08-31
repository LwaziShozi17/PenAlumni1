package com.example.penalumni.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "users")
data class User(
    @PrimaryKey val studentNumber: String,
    val name: String,
    val surname: String,
    val email: String,
    val password: String
)
