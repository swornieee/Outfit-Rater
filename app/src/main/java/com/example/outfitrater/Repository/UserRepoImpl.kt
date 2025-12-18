package com.example.outfitrater.Repository

import com.example.outfitrater.model.UserModel

class UserRepoImpl : UserRepo {
    override fun login(email: String, pass: String, callback: (Boolean, String) -> Unit) {
        // Mock implementation
        if (email.isNotBlank() && pass.length >= 6) {
            callback(true, "Login success")
        } else {
            callback(false, "Invalid email or password")
        }
    }

    override fun register(user: UserModel, pass: String, callback: (Boolean, String) -> Unit) {
        // Mock implementation
        if (user.email.isNotBlank() && pass.length >= 6) {
            callback(true, "Registration success")
        } else {
            callback(false, "Registration failed")
        }
    }
}
