package com.example.penalumni.data

import androidx.room.*
@Dao
interface UserDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertUser(user: User)

    @Query("SELECT * FROM users WHERE studentNumber = :studentNumber AND password = :password")
    suspend fun login(studentNumber: String, password: String): User?
}
