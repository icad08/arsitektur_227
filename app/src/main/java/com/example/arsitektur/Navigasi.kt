package com.example.arsitektur

import androidx.compose.runtime.Composable

enum class Navigasi {
    Formulir,
    Detail
}
@Composable
fun SiswaApp(
    // edit 1 : parameter viewModel
    modifier: Modifier = Modifier,
    viewModel: SiswaViewModel = viewModel(),
    navController: NavHostController = rememberNavController()
)