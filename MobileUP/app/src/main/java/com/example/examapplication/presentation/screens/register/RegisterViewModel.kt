package com.example.examapplication.presentation.screens.register

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.examapplication.domain.models.Rezult
import com.example.examapplication.domain.repository.SupabaseRepository
import com.example.examapplication.domain.states.AppState
import com.example.examapplication.domain.usecase.SignUpUseCase
import com.example.examapplication.presentation.utils.ValidEmail
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class RegisterViewModel @Inject constructor(
    private val signUpUseCase: SignUpUseCase
) : ViewModel()
{

    // состояния полей экрана регистрации
    private val _fieldsSignUp = MutableStateFlow(SignUpState())  //поля экрана signUp
    val fieldsSignUp: StateFlow<SignUpState> = _fieldsSignUp.asStateFlow()


    private val _appState =
        MutableStateFlow<AppState>(AppState.Initializing) // состояние приложения
    val appState: StateFlow<AppState> = _appState.asStateFlow()

    fun updateState(newState: SignUpState) {
        _fieldsSignUp.value = newState
    }


    // Публичная функция для регистрации
    fun SignUp() {
        viewModelScope.launch {
            if (validateFields()
            ) {
                _appState.value =
                    AppState.Loading   // когда нажали на кнопку "зарегистрироваться" остальные блокируются и начинается загрузка
                when (val result = signUpUseCase(
                    _fieldsSignUp.value.email,
                    _fieldsSignUp.value.password
                )) {
                    is Rezult.Success -> {
                        _appState.value = AppState.Success
                    }

                    is Rezult.Failure -> {
                        _appState.value =
                            AppState.Error(result.exception.message ?: "Registration error")
                    }
                }
            }
        }
    }


    private fun validateFields(): Boolean {
        var isValid = true

        // Сбросить ошибки
        _fieldsSignUp.value = _fieldsSignUp.value.copy(
            errorEmail = false,
            errorPassword = false
        )

        //поля email, пароль и подтв.пароля пустые
        if (_fieldsSignUp.value.email.isBlank() && _fieldsSignUp.value.password.isBlank()) {
            _fieldsSignUp.value.errorEmail = true
            _fieldsSignUp.value.errorPassword = true
            _appState.value = AppState.Error("fields are empty")
            return false
        } else {
            _fieldsSignUp.value.errorEmail = false
            _fieldsSignUp.value.errorPassword = false
        }

        //email не соответствует шаблону или пустой
        if (_fieldsSignUp.value.email.isBlank() || android.util.Patterns.EMAIL_ADDRESS.matcher(
                _fieldsSignUp.value.email
            )
                .matches() == false
        ) {
            _fieldsSignUp.value.errorEmail = true
            isValid = false
            _appState.value = AppState.Error("incorrect email format")
        } else {
            _fieldsSignUp.value.errorEmail = false
        }

        //пароль пустой или меньше 6 символов
        if (_fieldsSignUp.value.password.isBlank() || _fieldsSignUp.value.password.length < 6) {
            _fieldsSignUp.value.errorPassword = true
            isValid = false
            _appState.value = AppState.Error("incorrect password format")
        } else {
            _fieldsSignUp.value.errorPassword = false
        }



        return isValid
    }


    data class SignUpState (
        val email: String = "",
        var errorEmail:Boolean = false,
        val password: String = "",
        var errorPassword:Boolean = false,
        val userName:String = ""
    )

}