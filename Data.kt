package com.cuvalles.milista

import androidx.annotation.DrawableRes

class Data(
    val nombre: String,
    val description: String,
    val likes: Int,
    @DrawableRes val imagen: Int
)