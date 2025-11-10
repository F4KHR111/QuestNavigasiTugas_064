package com.example.questnavigasi.view

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.questnavigasi.ui.theme.Pink80
import com.example.questnavigasi.ui.theme.PurpleGrey40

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

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = PurpleGrey40
    ) {
        Column(modifier = Modifier.fillMaxSize()) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(100.dp)
                    .background(Pink80)
                    .padding(16.dp),
                contentAlignment = Alignment.BottomStart
            ){

            }
        }
    }
}