package com.ofppt.mvp.presenter

import android.icu.util.Calendar
import com.ofppt.mvp.modele.Person
import kotlin.math.PI

class CalculateAgePresenter(private val view: View): ICalculateAgePresenter {
    override fun calculeteYourAge(name: String, age: String) {
        val currentYear = Calendar.getInstance().get(Calendar.YEAR)
        val yourAge=currentYear- age.toInt()
        val person= Person(name, yourAge)
        view.getInfo(person)

    }
    interface View {
        fun getInfo(person: Person)
    }

}