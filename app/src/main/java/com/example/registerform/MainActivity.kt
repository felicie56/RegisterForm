package com.example.registerform

import android.graphics.Color
import android.os.Bundle
import android.view.View
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    // Khai báo các view
    private lateinit var etFirst: EditText
    private lateinit var etLast: EditText
    private lateinit var rgGender: RadioGroup
    private lateinit var etBirthday: EditText
    private lateinit var btnSelect: Button
    private lateinit var calendarContainer: FrameLayout
    private lateinit var calendarView: CalendarView
    private lateinit var etAddress: EditText
    private lateinit var etEmail: EditText
    private lateinit var cbAgree: CheckBox
    private lateinit var btnRegister: Button

    private var isCalendarVisible = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Ánh xạ các thành phần giao diện
        etFirst = findViewById(R.id.etFirst)
        etLast = findViewById(R.id.etLast)
        rgGender = findViewById(R.id.rgGender)
        etBirthday = findViewById(R.id.etBirthday)
        btnSelect = findViewById(R.id.btnSelect)
        calendarContainer = findViewById(R.id.calendarContainer)
        calendarView = findViewById(R.id.calendarView)
        etAddress = findViewById(R.id.etAddress)
        etEmail = findViewById(R.id.etEmail)
        cbAgree = findViewById(R.id.cbAgree)
        btnRegister = findViewById(R.id.btnRegister)

        // Nút Select: ẩn/hiện lịch
        btnSelect.setOnClickListener {
            isCalendarVisible = !isCalendarVisible
            calendarContainer.visibility = if (isCalendarVisible) View.VISIBLE else View.GONE
        }

        // Khi chọn ngày → hiển thị trong ô Birthday và ẩn lịch
        calendarView.setOnDateChangeListener { _, year, month, dayOfMonth ->
            val date = String.format("%02d/%02d/%04d", dayOfMonth, month + 1, year)
            etBirthday.setText(date)
            calendarContainer.visibility = View.GONE
            isCalendarVisible = false
        }

        // Khi nhấn Register → kiểm tra dữ liệu
        btnRegister.setOnClickListener {
            validateInputs()
        }
    }

    // Hàm kiểm tra các trường nhập
    private fun validateInputs() {
        var isValid = true

        // Reset lại màu nền (về trong suốt)
        val fields = listOf(etFirst, etLast, etBirthday, etAddress, etEmail)
        for (field in fields) field.setBackgroundColor(Color.TRANSPARENT)

        // Kiểm tra từng ô
        if (etFirst.text.isNullOrBlank()) {
            etFirst.setBackgroundColor(Color.parseColor("#FFCDD2"))
            isValid = false
        }
        if (etLast.text.isNullOrBlank()) {
            etLast.setBackgroundColor(Color.parseColor("#FFCDD2"))
            isValid = false
        }
        if (rgGender.checkedRadioButtonId == -1) {
            Toast.makeText(this, "Vui lòng chọn giới tính", Toast.LENGTH_SHORT).show()
            isValid = false
        }
        if (etBirthday.text.isNullOrBlank()) {
            etBirthday.setBackgroundColor(Color.parseColor("#FFCDD2"))
            isValid = false
        }
        if (etAddress.text.isNullOrBlank()) {
            etAddress.setBackgroundColor(Color.parseColor("#FFCDD2"))
            isValid = false
        }
        if (etEmail.text.isNullOrBlank()) {
            etEmail.setBackgroundColor(Color.parseColor("#FFCDD2"))
            isValid = false
        }
        if (!cbAgree.isChecked) {
            Toast.makeText(this, "Vui lòng đồng ý với điều khoản", Toast.LENGTH_SHORT).show()
            isValid = false
        }

        // Kết quả
        if (isValid) {
            Toast.makeText(this, "Đăng ký thành công!", Toast.LENGTH_SHORT).show()
        } else {
            Toast.makeText(this, "Vui lòng nhập đầy đủ thông tin!", Toast.LENGTH_SHORT).show()
        }
    }
}
