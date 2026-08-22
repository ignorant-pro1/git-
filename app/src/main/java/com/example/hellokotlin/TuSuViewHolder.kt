package com.example.hellokotlin

import android.view.View
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class TuSuViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
    val nameTextView: TextView = itemView.findViewById(R.id.tv_tusu_name)
    val descriptionTextView: TextView = itemView.findViewById(R.id.tv_tusu_description)
    val categoryTextView: TextView = itemView.findViewById(R.id.tv_tusu_category)
}
