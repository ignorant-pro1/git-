package com.example.hellokotlin

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class TuSuListActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_tusu_list)

        // 获取 RecyclerView
        val recyclerView = findViewById<RecyclerView>(R.id.recycler_view_tusu)
        
        // 设置 LayoutManager
        recyclerView.layoutManager = LinearLayoutManager(this)
        
        // 创建适配器并设置数据
        val adapter = TuSuAdapter(MockTuSuRepository.tuSuList)
        recyclerView.adapter = adapter
    }
}
