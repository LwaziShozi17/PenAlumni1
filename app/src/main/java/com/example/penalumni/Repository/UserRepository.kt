package com.example.penalumni.repository

import com.example.penalumni.data.User
import com.example.penalumni.data.UserDao

class UserRepository(private val dao: UserDao) {
    suspend fun registerUser(user: User) = dao.insertUser(user)
    suspend fun loginUser(studentNumber: String, password: String) =
        dao.login(studentNumber, password)
}
