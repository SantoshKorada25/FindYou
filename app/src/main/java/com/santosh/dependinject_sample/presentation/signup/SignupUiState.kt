package com.santosh.dependinject_sample.presentation.signup

data class SignupUiState(
    val username: String = "",
    val email: String = "",
    val password: String = "",
    val usernameError: String? = null,
    val emailError: String? = null,
    val passwordError: String? = null
)
