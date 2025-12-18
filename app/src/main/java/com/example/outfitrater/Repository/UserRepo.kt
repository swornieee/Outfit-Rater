package com.example.outfitrater.Repository

import com.example.outfitrater.model.UserModel

interface UserRepo {
    fun login(email: String, pass: String, callback: (Boolean, String) -> Unit)
    fun register(user: UserModel, pass: String, callback: (Boolean, String) -> Unit)
}
