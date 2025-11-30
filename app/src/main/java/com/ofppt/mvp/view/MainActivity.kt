package com.ofppt.mvp.view

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.ofppt.mvp.R
import com.ofppt.mvp.modele.Person
import com.ofppt.mvp.presenter.CalculateAgePresenter
import com.ofppt.mvp.presenter.ICalculateAgePresenter

class MainActivity : AppCompatActivity(), CalculateAgePresenter.View {

    lateinit var calculateAgePresenter: ICalculateAgePresenter

    private lateinit var textViewInfo: TextView
    private lateinit var editTextName: EditText
    private lateinit var editTextAge: EditText
    private lateinit var buttonCalculateAge: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        calculateAgePresenter = CalculateAgePresenter(this)

        textViewInfo = findViewById(R.id.textView_your_age)
        editTextName = findViewById(R.id.editText_name)
        editTextAge = findViewById(R.id.editText_age)
        buttonCalculateAge = findViewById(R.id.button_calculate_age)

        buttonCalculateAge.setOnClickListener {
            val name = editTextName.text.trim().toString()
            val age = editTextAge.text.trim().toString()
            calculateAgePresenter.calculeteYourAge(name, age)
        }
    }

    override fun getInfo(person: Person) {
        textViewInfo.text = "${person.name} your age: ${person.age}"
    }
}