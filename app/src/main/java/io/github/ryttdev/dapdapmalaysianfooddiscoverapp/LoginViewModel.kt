package io.github.ryttdev.dapdapmalaysianfooddiscoverapp

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class LoginUiState(
    val usernameInput: String = "Dapdap",
    val passwordInput: String = "123",
    val isPasswordVisible: Boolean = false,
    val isLoading: Boolean = false,
    val loginResult: String? = null,
    val errorMessage: String? = null
)

class LoginViewModel : ViewModel() {

    private val validUsername = "Dapdap"
    private val validPassword = "123"

    private val _uiState = MutableStateFlow(LoginUiState())
    val uiState: StateFlow<LoginUiState> = _uiState.asStateFlow()

    fun onUsernameChanged(username: String) {
        _uiState.update {
            it.copy(
                usernameInput = username,
                errorMessage = null,
                loginResult = null
            )
        }
    }

    fun onPasswordChanged(password: String) {
        _uiState.update {
            it.copy(
                passwordInput = password,
                errorMessage = null,
                loginResult = null
            )
        }
    }

    fun togglePasswordVisibility() {
        _uiState.update {
            it.copy(isPasswordVisible = !it.isPasswordVisible)
        }
    }

    fun submitLogin() {
        val currentState = _uiState.value
        if (currentState.usernameInput.isBlank()) {
            _uiState.update { it.copy(errorMessage = "Username cannot be empty") }
            return
        }
        if (currentState.passwordInput.isBlank()) {
            _uiState.update { it.copy(errorMessage = "Password cannot be empty") }
            return
        }

        _uiState.update {
            it.copy(
                isLoading = true,
                errorMessage = null,
                loginResult = null
            )
        }

        viewModelScope.launch {
            delay(1000)
            if (currentState.usernameInput.equals(validUsername, ignoreCase = true) &&
                currentState.passwordInput == validPassword
            ) {
                _uiState.update {
                    it.copy(
                        isLoading = false,
                        loginResult = "Login successful for ${it.usernameInput}!"
                    )
                }
            } else {
                _uiState.update {
                    it.copy(
                        isLoading = false,
                        errorMessage = "Nama pengguna atau kata laluan tidak sah (Guna Dapdap / 123)"
                    )
                }
            }
        }
    }
}
