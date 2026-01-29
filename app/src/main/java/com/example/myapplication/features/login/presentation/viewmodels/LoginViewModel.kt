package com.example.myapplication.features.login.presentation.viewmodels

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class LoginViewModel {
    private val _username = MutableStateFlow("")
    private val _password = MutableStateFlow("")
    val username = _username.asStateFlow()
    val password: StateFlow<String> = _password

    fun login(): Boolean {
        if(_username == username && _password == password){
            return true
        }else {
            return false
        }
    }
}