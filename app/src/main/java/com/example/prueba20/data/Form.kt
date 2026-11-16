package com.example.prueba20.data

import android.content.Context

object Form {
    fun returnQuestion(context: Context, opt: Int): String? {
        return DAOQuestions.readQuestion(context, opt)
    }

    fun getAll(context: Context): List<String> {
        return DAOQuestions.getAllQuestions(context)
    }
}
