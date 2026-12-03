package com.example.a126lttd02_act88_2415053122308

import android.view.LayoutInflater
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class VatTuAdapter (
    private val danhSach: List<VatTu>,
    private val khiChon: (String) -> Unit
): RecyclerView.Adapter<VatTuAdapter.Holder>(){
    class Holder(val dong: TextView): RecyclerView.ViewHolder(dong)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): Holder {
        val dong = LayoutInflater.from(parent.context)
            .inflate(android.R.layout.simple_list_item_1,parent,false)
        return Holder(dong as TextView)
    }

    override fun onBindViewHolder(holder: Holder, position: Int) {
        val vatTu = danhSach[position]
        holder.dong.text = vatTu.chiTiet()
        val ma = vatTu.maVatTu_2308
        holder.dong.setOnClickListener { khiChon(ma) }
    }

    override fun getItemCount(): Int {
        return danhSach.size
    }
}
