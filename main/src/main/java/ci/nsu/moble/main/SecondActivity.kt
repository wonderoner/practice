package ci.nsu.moble.main

import android.os.Bundle
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar

class SecondActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val message = intent.getStringExtra("message") ?: "Нет данных"

        val toolbar = Toolbar(this)
        toolbar.title = "Второй экран"
        toolbar.setTitleTextColor(android.graphics.Color.WHITE)
        toolbar.setBackgroundColor(android.graphics.Color.parseColor("#6200EE"))
        toolbar.setNavigationIcon(androidx.appcompat.R.drawable.abc_ic_ab_back_material)
        toolbar.setNavigationOnClickListener { finish() }

        val textView = TextView(this)
        textView.text = "Получено: $message"
        textView.textSize = 18f
        textView.setPadding(50, 50, 50, 50)
        textView.gravity = android.view.Gravity.CENTER

        val layout = LinearLayout(this)
        layout.orientation = LinearLayout.VERTICAL
        layout.addView(toolbar)
        layout.addView(textView)

        setContentView(layout)
    }
}