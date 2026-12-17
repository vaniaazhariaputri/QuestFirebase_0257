package com.example.praktikum14.view.route

import com.example.praktikum14.R
import com.example.praktikum14.view.route.DestinasiNavigasi


object DestinasiDetail: DestinasiNavigasi {
    override val route = "detail_siswa"
    override val titleRes = R.string.detail_siswa
    const val itemIdArg = "idSiswa"
    val routeWithArgs = "$route/{$itemIdArg}"
}