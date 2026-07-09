package com.pdmcourse2026.basictemplate.data.navegation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.navigation3.runtime.NavEntry
import androidx.navigation3.ui.NavDisplay
import androidx.lifecycle.viewmodel.compose.viewModel
import com.pdmcourse2026.basictemplate.screens.home.MenuScreen
import com.pdmcourse2026.basictemplate.screens.home.ResultScreen
import com.pdmcourse2026.basictemplate.screens.home.VoteScreen
import com.pdmcourse2026.basictemplate.screens.home.VoteViewModel
import com.pdmcourse2026.basictemplate.screens.options.OptionsScreen

@Composable
fun MainNavigation() {
    val backStack = remember { mutableStateListOf<Routes>(Routes.Menu) }
    val viewModel: VoteViewModel = viewModel(factory = VoteViewModel.Factory)

    NavDisplay(
        backStack = backStack,
        onBack = { backStack.removeLastOrNull() },
        entryProvider = { key ->
            when(key) {
                is Routes.Menu -> NavEntry(key) {
                    MenuScreen(
                        onNavigateToVotes = { backStack.add(Routes.Votes) },
                        onNavigateToOptions = { backStack.add(Routes.Options) }
                    )
                }
                is Routes.Votes -> NavEntry(key) {
                    VoteScreen(
                        onNavigateToResults = { 
                            backStack.add(Routes.Results) 
                        },
                        viewModel = viewModel
                    )
                }
                is Routes.Results -> NavEntry(key) {
                    ResultScreen(
                        onBack = { backStack.removeLastOrNull() },
                        viewModel = viewModel
                    )
                }
                is Routes.Options -> NavEntry(key) {
                    OptionsScreen()
                }
            }
        }
    )
}
