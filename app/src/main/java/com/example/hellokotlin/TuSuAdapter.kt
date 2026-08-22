package com.example.hellokotlin

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView

class TuSuAdapter(private val tuSuList: List<TuSu>) :
    RecyclerView.Adapter<TuSuViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TuSuViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_tusu, parent, false)
        return TuSuViewHolder(view)
    }

    override fun onBindViewHolder(holder: TuSuViewHolder, position: Int) {
        val tuSu = tuSuList[position]
        holder.nameTextView.text = tuSu.name
        holder.descriptionTextView.text = tuSu.description
        holder.categoryTextView.text = tuSu.category
    }

    override fun getItemCount(): Int = tuSuList.size
}
