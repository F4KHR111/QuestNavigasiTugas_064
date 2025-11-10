package com.example.questnavigasi.view

import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import com.example.questnavigasi.R

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TampilData(

){
    val items = listOf(
        stringResource(id = R.string.nama_lengkap) to "R. Muhammad Fakhri Wirdiyan",
        stringResource(id = R.string.jenis_kelamin) to "Laki-Laki",
        stringResource(id = R.string.alamat) to "Gamping"
    )
}