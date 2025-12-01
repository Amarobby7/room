package com.example.app.data

import androidx.room.*

@Dao
interface PasswordDao {
    @Query("SELECT * FROM password_table WHERE id = 1")
    suspend fun getPassword(): PasswordEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun savePassword(password: PasswordEntity)
}
