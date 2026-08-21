package com.example.hellokotlin

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.textfield.TextInputEditText
import com.google.android.material.textfield.TextInputLayout

class ChatActivity : AppCompatActivity() {
    private lateinit var recyclerView: RecyclerView
    private lateinit var messageAdapter: MessageAdapter
    private lateinit var editTextMessage: TextInputEditText
    private lateinit var sendButton: Button
    private val messages = mutableListOf<Message>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_chat)

        // 初始化 UI 组件
        recyclerView = findViewById(R.id.recycler_view_messages)
        editTextMessage = findViewById(R.id.edit_text_message)
        sendButton = findViewById(R.id.send_button)

        // 初始化消息适配器
        messageAdapter = MessageAdapter(messages)
        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = messageAdapter

        // 设置初始 mock 消息
        initializeMockMessages()

        // 设置发送按钮点击事件
        sendButton.setOnClickListener {
            sendMessage()
        }

        // 设置输入框回车键发送
        editTextMessage.setOnEditorActionListener { _, _, _ ->
            sendMessage()
            true
        }
    }

    private fun initializeMockMessages() {
        // 添加一些初始的 mock 消息
        messages.add(Message("你好！", "user", System.currentTimeMillis()))
        messages.add(Message("欢迎来到聊天界面！", "system", System.currentTimeMillis() + 1000))
        messages.add(Message("这是一个使用 mock 数据的聊天界面。", "system", System.currentTimeMillis() + 2000))
        messages.add(Message("你可以输入消息并点击发送按钮。", "system", System.currentTimeMillis() + 3000))
        messageAdapter.notifyDataSetChanged()
    }

    private fun sendMessage() {
        val messageText = editTextMessage.text.toString().trim()
        if (messageText.isNotEmpty()) {
            // 添加用户消息
            val userMessage = Message(messageText, "user", System.currentTimeMillis())
            messages.add(userMessage)
            
            // 添加系统回复（mock）
            val replyMessage = Message("收到：$messageText", "system", System.currentTimeMillis() + 500)
            messages.add(replyMessage)
            
            // 更新 UI
            messageAdapter.notifyDataSetChanged()
            
            // 清空输入框
            editTextMessage.text.clear()
            
            // 滚动到最新消息
            recyclerView.scrollToPosition(messages.size - 1)
        }
    }
}

// 消息数据类
data class Message(
    val text: String,
    val sender: String, // "user" 或 "system"
    val timestamp: Long
)

// 消息适配器（简化版，避免依赖外部布局）
class MessageAdapter(private val messages: List<Message>) : androidx.recyclerview.widget.RecyclerView.Adapter<MessageViewHolder>() {
    override fun onCreateViewHolder(parent: androidx.recyclerview.widget.RecyclerView, viewType: Int): MessageViewHolder {
        // 使用简单的 TextView 作为消息项
        val textView = android.widget.TextView(parent.context)
        textView.setPadding(16, 12, 16, 12)
        textView.textSize = 16f
        return MessageViewHolder(textView)
    }

    override fun onBindViewHolder(holder: MessageViewHolder, position: Int) {
        val message = messages[position]
        holder.bind(message)
    }

    override fun getItemCount(): Int = messages.size
}

// 消息视图持有者（简化版）
class MessageViewHolder(private val view: android.widget.TextView) : androidx.recyclerview.widget.RecyclerView.ViewHolder(view) {
    fun bind(message: Message) {
        val senderText = if (message.sender == "user") "你: " else "系统: "
        val timeString = java.text.SimpleDateFormat("HH:mm", java.util.Locale.getDefault()).format(java.util.Date(message.timestamp))
        view.text = "$senderText${message.text} [$timeString]"
        
        // 根据发送者设置不同的颜色
        if (message.sender == "user") {
            view.setTextColor(android.graphics.Color.parseColor("#1976D2")) // 蓝色
        } else {
            view.setTextColor(android.graphics.Color.parseColor("#333333")) // 黑色
        }
    }
}