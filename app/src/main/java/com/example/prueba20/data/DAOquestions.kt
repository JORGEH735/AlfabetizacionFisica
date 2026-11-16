package com.example.prueba20.data

import android.content.Context

object DAOQuestions {
    fun readQuestion(context: Context, opt: Int): String? {
        return try {
            val inputStream = context.assets.open("questions.txt")
            val lines = inputStream.bufferedReader().readLines()
            if (opt in lines.indices) lines[opt] else null
        } catch (e: Exception) {
            e.printStackTrace()
            null
        }
    }

    fun getAllQuestions(context: Context): List<String> {
        return try {
            context.assets.open("questions.txt")
                .bufferedReader()
                .readLines()
        } catch (e: Exception) {
            emptyList()
        }
    }
}