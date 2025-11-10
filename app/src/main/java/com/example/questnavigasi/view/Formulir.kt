package com.example.questnavigasi.view

import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun Formulir(
    OnSubmitButtonClick: () -> Unit,
    modifier: Modifier = Modifier) {
    val dummyTextValue = remember { mutableStateOf("") }
    val dummyOnValueChange: (String) -> Unit = {}

    val selectedGender = ""
    val selectedStatus = ""

    val genderOptions = listOf("Laki-laki", "Perempuan")
    val statusOptions = listOf("Janda", "Lajang", "Duda")


}