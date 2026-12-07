package com.example.ucp2.repositori

import android.content.Context

class TokenManager(context: Context) {
    private val pref = context.getSharedPreferences("auth", Context.MODE_PRIVATE)

    fun saveToken(token: String) = pref.edit().putString("token", token).apply()

    fun getToken(): String? = pref.getString("token", null)

    fun clear() = pref.edit().remove("token").apply()
}