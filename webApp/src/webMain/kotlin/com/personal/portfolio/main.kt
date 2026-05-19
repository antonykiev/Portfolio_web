package com.personal.portfolio

import androidx.compose.ui.ExperimentalComposeUiApi
import androidx.compose.ui.window.ComposeViewport
import com.personal.portfolio.ui.PortfolioPage

@OptIn(ExperimentalComposeUiApi::class)
fun main() {
    ComposeViewport {
//        App()
        PortfolioPage()
    }
}