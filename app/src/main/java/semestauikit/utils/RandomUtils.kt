package com.semestalabs.semestauikit.utils

import kotlin.random.Random

fun randomNumberInFloatRange(min: Float, max: Float): Float {
    require(min < max) { "Invalid range" }
    return Random.nextFloat() * (max - min) + min
}

fun randomNumberInIntRange(min: Int, max: Int): Int {
    require(min < max) { "Invalid range" }
    return Random.nextInt(max - min + 1) + min
}