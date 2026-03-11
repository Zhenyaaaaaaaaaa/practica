package com.example.examapplication.presentation.screens.register

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import com.example.examapplication.R
import com.example.examapplication.domain.states.AppState
import com.example.examapplication.presentation.navigation.NavigationRoot
import com.example.examapplication.presentation.ui.theme.ButtonBlue
import com.example.examapplication.presentation.ui.theme.Hint
import com.example.examapplication.presentation.ui.theme.RalewayFontFamily
import kotlinx.coroutines.delay

@Composable
fun RegisterScreen(
    navController: NavController,
    viewModel: RegisterViewModel = hiltViewModel()
) {
    val context = LocalContext.current
    val fieldsSignUp by viewModel.fieldsSignUp.collectAsState()   //состояние полей из ViewModel на экране signUp
    val appState by viewModel.appState.collectAsState()


    // Локальные состояния для полей ввода
    var name by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var checked by remember { mutableStateOf(false) }
    var firstname by remember { mutableStateOf("") }
    var lastname by remember { mutableStateOf("") }
    var phone by remember { mutableStateOf("") }
    var address by remember { mutableStateOf("") }
    var showDialog by remember { mutableStateOf(false) }
    var dialogText by remember { mutableStateOf("") }

    // Состояние для видимости пароля
    var passwordVisible by remember { mutableStateOf(false) }

    // Локальные ошибки валидации
    var nameError by remember { mutableStateOf<String?>(null) }
    var emailError by remember { mutableStateOf<String?>(null) }
    var passwordError by remember { mutableStateOf<String?>(null) }

    // Обработка успешной регистрации
//    LaunchedEffect(key1 = state) {
//        when (state) {
//            is RegisterViewModel.RegisterState.Success -> {
//                android.widget.Toast.makeText(
//                    context,
//                    "Регистрация успешна! Теперь вы можете войти.",
//                    android.widget.Toast.LENGTH_LONG
//                ).show()
//
//                delay(500)
//                navController.navigate(NavigationRoot.SIGN_IN) {
//                    popUpTo(NavigationRoot.REGISTER) { inclusive = true }
//                }
//                viewModel.resetState()
//            }
//            else -> {}
//        }
//    }

    Column(modifier = Modifier.fillMaxSize()) {
        Spacer(modifier = Modifier.height(80.dp))

        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.fillMaxWidth()
        ) {
            Spacer(modifier = Modifier.height(40.dp))
            Text(
                text = "Регистрация",
                fontFamily = RalewayFontFamily,
                fontWeight = FontWeight.ExtraBold,
                fontStyle = FontStyle.Normal,
                fontSize = 34.sp,
            )
            Spacer(modifier = Modifier.height(10.dp))
            Text(
                text = "Заполните Свои Данные",
                fontFamily = RalewayFontFamily,
                fontWeight = FontWeight.SemiBold,
                fontStyle = FontStyle.Normal,
                fontSize = 16.sp,
                color = Color.Black
            )
            Spacer(modifier = Modifier.height(50.dp))
        }

        Column(
            modifier = Modifier
                .padding(horizontal = 30.dp)
                .fillMaxWidth()
        ) {
            // Поле для имени
            Text(
                text = "Ваше имя",
                fontFamily = RalewayFontFamily,
                fontWeight = FontWeight.ExtraBold,
                fontStyle = FontStyle.Normal,
                fontSize = 16.sp
            )
            TextField(
                value = fieldsSignUp.userName,
                onValueChange = {
                    viewModel.updateState(fieldsSignUp.copy(userName = it))
                },
                shape = RoundedCornerShape(15.dp),
                colors = TextFieldDefaults.colors(
                    unfocusedIndicatorColor = Color.Transparent,
                    focusedIndicatorColor = Color.Transparent,
                    focusedContainerColor = Color.White,
                    unfocusedContainerColor = Color.White,
                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 10.dp),
                placeholder = { Text(text = "xxxxxxxx", color = Hint) },
                isError = nameError != null,
                supportingText = if (nameError != null) {
                    { Text(text = nameError!!, color = Color.Red, fontSize = 12.sp) }
                } else null
            )

            // Поле для email
            Text(
                text = "Email",
                fontFamily = RalewayFontFamily,
                fontWeight = FontWeight.ExtraBold,
                fontStyle = FontStyle.Normal,
                fontSize = 16.sp,
            )
            TextField(
                value = fieldsSignUp.email,
                onValueChange = {
                    viewModel.updateState(fieldsSignUp.copy(email = it))
                },
                shape = RoundedCornerShape(15.dp),
                colors = TextFieldDefaults.colors(
                    unfocusedIndicatorColor = Color.Transparent,
                    focusedIndicatorColor = Color.Transparent,
                    focusedContainerColor = Color.White,
                    unfocusedContainerColor = Color.White,
                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 10.dp),
                placeholder = { Text(text = "xyz@gmail.com", color = Hint) },
                isError = emailError != null,
                supportingText = if (emailError != null) {
                    { Text(text = emailError!!, color = Color.Red, fontSize = 12.sp) }
                } else null
            )

            // Поле для пароля
            Text(
                text = "Пароль",
                fontFamily = RalewayFontFamily,
                fontWeight = FontWeight.ExtraBold,
                fontStyle = FontStyle.Normal,
                fontSize = 16.sp,
            )
            TextField(
                value = fieldsSignUp.password,
                onValueChange = {
                    viewModel.updateState(fieldsSignUp.copy(password = it))
                },
                shape = RoundedCornerShape(15.dp),
                colors = TextFieldDefaults.colors(
                    unfocusedIndicatorColor = Color.Transparent,
                    focusedIndicatorColor = Color.Transparent,
                    focusedContainerColor = Color.White,
                    unfocusedContainerColor = Color.White,
                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 10.dp),
                placeholder = { Text(text = "••••••", color = Hint) },
                trailingIcon = {
                    val icon = if (passwordVisible)
                        R.drawable.eye_open
                    else
                        R.drawable.eye_close

                    Image(
                        painter = painterResource(id = icon),
                        contentDescription = if (passwordVisible) "Скрыть пароль" else "Показать пароль",
                        modifier = Modifier
                            .size(19.dp)
                            .clickable { passwordVisible = !passwordVisible }
                    )
                },
                visualTransformation = if (passwordVisible)
                    VisualTransformation.None
                else
                    PasswordVisualTransformation(),
                isError = passwordError != null,
                supportingText = if (passwordError != null) {
                    { Text(text = passwordError!!, color = Color.Red, fontSize = 12.sp) }
                } else null
            )

            // Строка с согласием
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 10.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Checkbox(
                    checked = checked,
                    onCheckedChange = { checked = it }
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = "Даю согласие на обработку персональных данных",
                    fontFamily = RalewayFontFamily,
                    fontWeight = FontWeight.ExtraBold,
                    fontStyle = FontStyle.Normal,
                    fontSize = 14.sp,
                    textDecoration = TextDecoration.Underline
                )
            }

            Spacer(modifier = Modifier.height(10.dp))

//            // Кнопка регистрации
//            Button(
//                onClick = {
//                    // Валидация полей
//                    var isValid = true
//
//                    if (name.isBlank()) {
//                        nameError = "Введите имя"
//                        isValid = false
//                    }
//
//                    if (email.isBlank()) {
//                        emailError = "Введите email"
//                        isValid = false
//                    }
//
//                    if (password.isBlank()) {
//                        passwordError = "Введите пароль"
//                        isValid = false
//                    } else if (password.length < 6) {
//                        passwordError = "Пароль должен быть не менее 6 символов"
//                        isValid = false
//                    }
//
//                    if (!checked) {
//                        android.widget.Toast.makeText(
//                            context,
//                            "Необходимо согласие на обработку персональных данных",
//                            android.widget.Toast.LENGTH_SHORT
//                        ).show()
//                        isValid = false
//                    }
////
////                    if (isValid) {
////                        viewModel.register(name, null, email, password,checked)
////                    }
//                },
//                modifier = Modifier
//                    .fillMaxWidth()
//                    .height(50.dp),
//                shape = RoundedCornerShape(10.dp),
//                colors = ButtonDefaults.buttonColors(
//                    containerColor = ButtonBlue
//                ),
//                enabled = state !is RegisterViewModel.RegisterState.Loading
//            ) {
//                if (state is RegisterViewModel.RegisterState.Loading) {
//                    CircularProgressIndicator(
//                        modifier = Modifier.size(24.dp),
//                        color = Color.White
//                    )
//                } else {
//                    Text(
//                        text = "Зарегистрироваться",
//                        fontFamily = RalewayFontFamily,
//                        fontWeight = FontWeight.ExtraBold,
//                        fontStyle = FontStyle.Normal,
//                        fontSize = 16.sp
//                    )
//                }
//            }
//
//            // Отображение ошибки от сервера
//            if (appState is RegisterViewModel..Error) {
//                Spacer(modifier = Modifier.height(8.dp))
//                Text(
//                    text = (state as RegisterViewModel.RegisterState.Error).message,
//                    color = Color.Red,
//                    fontSize = 14.sp,
//                    modifier = Modifier.padding(horizontal = 8.dp)
//                )
//            }

            when (appState) {
                is AppState.Loading -> {
                    ButtonCastom(
                        "Зарегистрируйтесь",
                        false,
                    ) { viewModel.SignUp() }  //кнопка заблокирована
                }

                is AppState.Initializing -> {
                    ButtonCastom(
                        "Зарегистрируйтесь",
                        true,
                    ) { viewModel.SignUp() }
                }

                is AppState.Success -> {
                    navController.navigate(NavigationRoot.SIGN_IN)
                    {
                        popUpTo(NavigationRoot.REGISTER) {
                            inclusive = true
                        }
                    }
                }

                is AppState.Error -> {
                    ButtonCastom(
                        "Зарегистрируйтесь",
                        true,
                    ) { viewModel.SignUp() }
//                LaunchedEffect(key1 = 1000) {
//                    // вывод сообщений об ошибках
//                    ShowError((appState as AppState.Error).message, context)
//                }
                    Text(
                        text = (appState as AppState.Error).message,
                        modifier = Modifier.padding(bottom = 16.dp),
                        color = Color.Black
                    )
                }
            }


            Spacer(modifier = Modifier.height(150.dp))

            // Ссылка на вход
            Row(
                horizontalArrangement = Arrangement.Center,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = "Есть аккаунт? ",
                    fontFamily = RalewayFontFamily,
                    fontWeight = FontWeight.ExtraBold,
                    fontStyle = FontStyle.Normal,
                    fontSize = 16.sp
                )
                Text(
                    text = "Войти",
                    fontFamily = RalewayFontFamily,
                    fontWeight = FontWeight.ExtraBold,
                    fontStyle = FontStyle.Normal,
                    fontSize = 16.sp,
                    color = ButtonBlue,
                    modifier = Modifier.clickable {
                        navController.navigate(NavigationRoot.SIGN_IN) {
                            popUpTo(NavigationRoot.REGISTER) { inclusive = true }
                        }
                    }
                )
            }
        }
    }
}

@Composable
fun ButtonCastom(label: String, enbl: Boolean,onClick: () -> Unit) {


    Button(
        onClick = onClick,
        colors = ButtonDefaults.buttonColors(
            contentColor = Color.White
        ),
        shape = RoundedCornerShape(17.dp),
        enabled = enbl,
        modifier = Modifier
            .fillMaxWidth()
            .height(53.dp)
    ) {
        Text(text = label, color = Color.White, fontSize = 20.sp)
    }
}
