package com.example.a126lttd02_act88_2415053122308

fun String.chuanHoaTen_2308(): String = trim()

fun String.vietTatTen_2308(): String = split(Regex("[\\p{S}\\s]+"))
    .filter { it.isNotEmpty() }
    .joinToString ("" ) {it.first().uppercase()}
object QuyTacVatTu_2308 {
    fun taoMaVatTu_2308(soThuTu: Int): String = "VT$soThuTu"

    fun phanLoai_2308(soLuong: Int): String = when(soLuong){
        in 1..3 -> "Tồn ít"
        in 4..6 -> "Tồn vừa"
        in 7..9 -> "Tồn nhiều"
        else -> "Không hợp lệ"
    }
}