package com.ute.a126lttd02_act88_2415053122226

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AlertDialog
import androidx.recyclerview.widget.LinearLayoutManager
import com.ute.a126lttd02_act88_2415053122226.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private val dsVatTu = mutableListOf<VatTu>()
    private lateinit var adapter: VatTuAdapter
    private var demMa = 0
    private var maDangChon: String? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        adapter = VatTuAdapter(dsVatTu) {vt ->
            maDangChon = vt.maVatTu_2226
            capNhatDongDangChon()
            hienDialogChiTiet(vt.maVatTu_2226)
        }
        binding.rvVatTu.layoutManager = LinearLayoutManager(this)
        binding.rvVatTu.adapter = adapter
    }
    private fun capNhatDongDangChon() {
        val vt = dsVatTu.find { it.maVatTu_2226 == maDangChon }
        binding.txtDangChon.text = if (vt != null) {
            "Đang chọn: ${vt.maVatTu_2226} - ${vt.tenVatTu_2226} (Tồn đầu: ${vt.tonDau_2226})"
        } else {
            "Đang chọn: Chưa chọn"
        }
    }

    private fun hienDialogChiTiet(ma:String) {
        val vt = dsVatTu.find {it.maVatTu_2226 == ma } ?: return
        val noiDung = "Mã vật tư: ${vt.maVatTu_2226}\n" +
                "Tên đầy đủ: ${vt.tenVatTu_2226}\n" +
                "Số lượng ban đầu: ${vt.tonDau_2226}\n" +
                "Tên viết tắt: ${vt.tenVietTat_2226}\n" +
                "Nhóm phân loại: ${vt.nhomTonKho_2226}"
        AlertDialog.Builder(this)
            .setTitle("Chi tiết vật tư")
            .setMessage(noiDung)
            .setPositiveButton("Đóng", null)
            .show()
    }
}