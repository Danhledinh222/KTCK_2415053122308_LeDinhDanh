package com.example.a126lttd02_act88_2415053122308

class VatTu (
    val maVatTu_2308: String,
    val tenVatTu_2308: String,
    val tonDau_2308: Int,
    val tenVietTat_2308: String,
    val nhomTon_2308: String,
    val daCachLy_2308:Int=0,
    val soDot_2308:Int=0,
    val ghiChu_2308:String=""

){
    fun chiTiet(): String =
        "$maVatTu_2308 . $tenVatTu_2308 . tồn đầu $tonDau_2308\n" +
                "Viết tắt: $tenVietTat_2308 . Nhóm: $nhomTon_2308"
}