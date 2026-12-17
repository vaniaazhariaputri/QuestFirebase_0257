package com.example.praktikum14.view

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.praktikum14.R
import com.example.praktikum14.modeldata.DetailSiswa
import com.example.praktikum14.modeldata.UIStateSiswa
import com.example.praktikum14.view.route.DestinasiEntry
import com.example.praktikum14.viewmodel.EntryViewModel
import com.example.praktikum14.viewmodel.PenyediaViewModel
import kotlinx.coroutines.launch

