
package com.icall.phone

import android.app.Activity
import android.os.Bundle
import android.content.Intent
import android.net.Uri
import android.graphics.Color
import android.view.Gravity
import android.view.View
import android.widget.*

class MainActivity : Activity() {

    private lateinit var number: EditText

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this)
        layout.orientation = LinearLayout.VERTICAL
        layout.gravity = Gravity.CENTER
        layout.setPadding(24, 30, 24, 30)
        layout.setBackgroundColor(Color.rgb(20, 20, 22))

        val title = TextView(this)
        title.text = "iCall"
        title.textSize = 32f
        title.setTextColor(Color.WHITE)
        title.gravity = Gravity.CENTER

        layout.addView(title)

        number = EditText(this)
        number.hint = "Enter phone number"
        number.textSize = 25f
        number.setTextColor(Color.WHITE)
        number.setHintTextColor(Color.GRAY)
        number.gravity = Gravity.CENTER
        number.inputType = 3

        layout.addView(number)

        val digits = arrayOf(
            "1", "2", "3",
            "4", "5", "6",
            "7", "8", "9",
            "*", "0", "#"
        )

        for (i in digits.indices step 3) {
            val row = LinearLayout(this)
            row.gravity = Gravity.CENTER

            for (j in i until minOf(i + 3, digits.size)) {
                val button = Button(this)
                button.text = digits[j]
                button.textSize = 23f

                button.setOnClickListener {
                    number.append(digits[j])
                }

                row.addView(
                    button,
                    LinearLayout.LayoutParams(90, 65)
                )
            }

            layout.addView(row)
        }

        val call = Button(this)
        call.text = "CALL"
        call.textSize = 20f

        call.setOnClickListener {
            val phone = number.text.toString()

            if (phone.isNotBlank()) {
                val intent = Intent(
                    Intent.ACTION_DIAL,
                    Uri.parse("tel:$phone")
                )
                startActivity(intent)
            }
        }

        layout.addView(call)

        setContentView(layout)
    }
}
