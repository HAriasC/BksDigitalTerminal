package com.bks.terminal

import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Window
import androidx.compose.ui.window.WindowPosition
import androidx.compose.ui.window.application
import androidx.compose.ui.window.rememberWindowState

fun main(args: Array<String>) {
    application {
        val windowState = rememberWindowState(
            width = 1024.dp,
            height = 768.dp,
            position = WindowPosition.Aligned(androidx.compose.ui.Alignment.Center)
        )

        Window(
            onCloseRequest = ::exitApplication,
            state = windowState,
            title = "BKS - Terminal Digital de Autoservicio",
            resizable = false
        ) {
            App()
        }
    }
}
