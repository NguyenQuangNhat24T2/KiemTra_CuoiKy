package com.ute.a126lttd02_act88_2415053122226

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.ute.a126lttd02_act88_2415053122226.databinding.ItemVatTuBinding

class VatTuAdapter(
    private val dsVatTu: List<VatTu>,
    private val onChonVatTu: (VatTu) -> Unit
) : RecyclerView.Adapter<VatTuAdapter.VatTuViewHolder>() {
    inner class VatTuViewHolder(val binding: ItemVatTuBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VatTuViewHolder {
        val binding: ItemVatTuBinding.inflate(
        LayoutInflater.from((parent.context), parent, false)
        )
        return VatTuViewHolder(binding)
    }

    override fun onBindViewHolder(holder: VatTuViewHolder, position: Int) {
        val vt = dsVatTu[position]
        holder.binding.tvDongChinh.text =
            "${vt.maVatTu_2226} - ${vt.tenVatTu_2226} - tồn dầu ${vt.tonDau_2226}"
        holder.binding.tvDongPhu.text =
            "Viết tắt: ${vt.tenVietTat_2226} | Nhóm: ${vt.nhomTonKho_2226}"
        holder.binding.root.setOnClickListener { onChonVatTu(vt) }
    }

    override fun getItemCount(): Int = dsVatTu.size
}