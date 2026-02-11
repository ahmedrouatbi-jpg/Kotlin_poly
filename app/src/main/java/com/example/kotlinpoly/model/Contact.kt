package com.example.kotlinpoly.model

import com.example.kotlinpoly.R

class Contact(
    val id: Int,
    val name: String,
    val phone: String,
    val email: String,
    val profileImg: Int
) {
    companion object {
        fun getSampleContacts(): MutableList<Contact>{
            return mutableListOf(
                Contact(1, "Ahmed", "5551234", "alice@gmail.com", R.drawable.profile),
                Contact(2, "Fatma", "5551234", "Fatma@gmail.com", R.drawable.profile),
                Contact(3, "Mohamed", "5551234", "Mohamed@gmail.com", R.drawable.profile),
                Contact(4, "Sawsen", "5551234", "Sawsen@gmail.com", R.drawable.profile),
            )
        }
    }
}