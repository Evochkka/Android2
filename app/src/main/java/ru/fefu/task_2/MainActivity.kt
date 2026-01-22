package ru.fefu.task_2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import ru.fefu.task_2.ui.screens.HistoryScreen
import ru.fefu.task_2.ui.screens.HomeScreen
import ru.fefu.task_2.ui.screens.InputScreen
import ru.fefu.task_2.ui.screens.ResultScreen
import ru.fefu.task_2.ui.theme.Task2Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Task2Theme {
                val navController = rememberNavController()
                val viewModel: SplitViewModel = viewModel()
                val uiState by viewModel.uiState.collectAsState()

                NavHost(navController = navController, startDestination = "home") {
                    composable("home") {
                        HomeScreen(
                            onStartClick = { navController.navigate("input") }
                        )
                    }
                    composable("input") {
                        InputScreen(
                            uiState = uiState,
                            onTotalChange = viewModel::onTotalChange,
                            onPeopleChange = viewModel::onPeopleChange,
                            onTipChange = viewModel::onTipChange,
                            onCalculate = {
                                val id = viewModel.calculate()
                                if (id != null) {
                                    navController.navigate("result/$id")
                                }
                            },
                            onHistoryClick = { navController.navigate("history") }
                        )
                    }
                    composable(
                        route = "result/{calcId}",
                        arguments = listOf(navArgument("calcId") { type = NavType.StringType })
                    ) { backStackEntry ->
                        val calcId = backStackEntry.arguments?.getString("calcId")
                        val calculation = calcId?.let { viewModel.getCalculation(it) }

                        if (calculation != null) {
                            ResultScreen(
                                calculation = calculation,
                                onBackToEdit = { navController.popBackStack() },
                                onNewCalculation = {
                                    viewModel.resetInput()
                                    navController.popBackStack("input", inclusive = false)
                                }
                            )
                        } else {
                            navController.popBackStack()
                        }
                    }
                    composable("history") {
                        HistoryScreen(
                            history = uiState.history,
                            onSelectCalculation = { id ->
                                navController.navigate("result/$id")
                            },
                            onBack = { navController.popBackStack() }
                        )
                    }
                }
            }
        }
    }
}
