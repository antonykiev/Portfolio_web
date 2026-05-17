package com.personal.portfolio

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.*
import com.personal.portfolio.architecture.ElmStore
import com.personal.portfolio.features.MainModel
import com.personal.portfolio.features.MainMsg
import com.personal.portfolio.features.MainUpdater
import com.personal.portfolio.features.MainView
import com.personal.portfolio.features.MainEffect

@Composable
fun App() {
    val scope = rememberCoroutineScope()
    
    // The ElmStore acts as the Single Source of Truth for the entire application state.
    val store = remember {
        ElmStore(
            initialModel = MainModel(),
            updater = MainUpdater(),
            effectHandler = { effect ->
                // Global effect handling (Navigation, Analytics, API calls that affect multiple modules)
                when (effect) {
                    is MainEffect.Blog -> { /* Handle Blog side-effects */ }
                    is MainEffect.GitHub -> { /* Handle GitHub side-effects */ }
                    else -> {}
                }
            },
            scope = scope
        )
    }

    val state by store.state.collectAsState()

    MaterialTheme {
        MainView(
            model = state,
            dispatch = { msg -> store.dispatch(msg) }
        )
    }
}
