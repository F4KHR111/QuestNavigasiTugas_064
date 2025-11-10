package com.example.questnavigasi.view

import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.colorResource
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
    Scaffold(modifier = Modifier,
        {
            TopAppBar(
                title = {Text(text = stringResource(id = R.string.tampil),
                    color = Color.White
                )},
                colors = TopAppBarDefaults
                    .mediumTopAppBarColors(colorResource
                        (id = R.color.teal_700)
                    )
            )
        }){

    }
}