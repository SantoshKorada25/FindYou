package com.santosh.dependinject_sample.presentation.navigation
import android.net.Uri
import androidx.compose.runtime.Composable
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.santosh.dependinject_sample.domain.model.RandomUser
import com.santosh.dependinject_sample.presentation.Display.DisplayScreen
import com.santosh.dependinject_sample.presentation.login.LoginScreen
import com.santosh.dependinject_sample.presentation.login.LoginViewModel
import com.santosh.dependinject_sample.presentation.signup.SignupScreen
import com.santosh.dependinject_sample.presentation.signup.SignupViewModel
import com.santosh.dependinject_sample.presentation.userDetail.UserDetailScreen

sealed class Screen(val route: String) {
        object Login : Screen("login")
        object signup : Screen("signup")
        object Display : Screen("display/{id}") {   // with argument
            fun passId(id: String) = "display/$id"
        }
        object UserDetail : Screen("userDetail/{title}/{first}/{last}/{pic}"){
            fun passUser( user: RandomUser) : String {
                return "userDetail/${user.title}/${user.firstName}/${user.secondName}/${Uri.encode(user.picUrl)}"
            }
        }
    }

    @Composable
    fun AppNavGraph(startDestination: String = Screen.Login.route) {
        val navController = rememberNavController()
        NavHost(navController = navController, startDestination = startDestination) {
            composable(Screen.Login.route){
                val loginViewModel : LoginViewModel = hiltViewModel()
                LoginScreen(
                    onNavigateToSignup = {navController.navigate(Screen.signup.route)} ,
                    viewModel = loginViewModel ,
                    onLoginSuccess = { id -> navController.navigate(
                    Screen.Display.passId(id)) {
                        popUpTo(Screen.Login.route){inclusive=true}
                    }
                })
            }
            composable(Screen.signup.route){
                val signupViewModel: SignupViewModel = hiltViewModel()
                SignupScreen ( viewModel = signupViewModel,onSignupSuccess = { navController.navigate(Screen.Login.route) {
                    popUpTo(Screen.Login.route) { inclusive = true }
                }})
            }
            composable(
                route = Screen.Display.route,
                arguments = listOf(navArgument("id") { type = NavType.StringType })
            ) { backStackEntry ->
                val id = backStackEntry.arguments?.getString("id") ?: ""
                DisplayScreen(id, onLogOut = {navController.navigate(Screen.Login.route){popUpTo(0)} } , navController = navController)
            }

            composable(
                route = Screen.UserDetail.route, arguments = listOf(
                    navArgument ("title"){type = NavType.StringType},
                    navArgument ("first"){type = NavType.StringType},
                    navArgument ("last"){type = NavType.StringType},
                    navArgument ("pic"){type = NavType.StringType},
                )
            ) {backStackEntry ->
                val title = backStackEntry.arguments?.getString("title") ?: ""
                val first = backStackEntry.arguments?.getString("first") ?: ""
                val last = backStackEntry.arguments?.getString("last") ?: ""
                val pic = backStackEntry.arguments?.getString("pic") ?: ""
                UserDetailScreen(title, first, last, pic)
            }

        }

    }