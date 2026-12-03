package com.ute.a126lttd02_act88_2415053122226

data class VatTu(
        val maVatTu_2226: String,
        val tenVatTu_2226: String,
        val tonDau_2226: Int,
        val tenVietTat_2226: String,
        val nhomTonKho_2226: String
)

fun String.chuanHoaTen_2226(): String = this.trim()

fun String.vietTatTen_2226(): String{
        val tu = this.trim().split(Regex("\\s+")).filter { it.isNotEmpty() }
        return tu.joinToString("") { it.first().uppercase() }
}
object QuyTacVatTu_2226 {
        fun taoMaVatTu_2226(soThuTu: Int): String = "VT$soThuTu"

        fun phanLoai_2226(soLuong: Int): String = when (soLuong) {
                in 1..3 -> "Tồn ít"
                in 4..6 -> "Tồn vừa"
                in 7..9 -> "Tồn nhiều"
                else -> "Không hợp lệ"
        }
}