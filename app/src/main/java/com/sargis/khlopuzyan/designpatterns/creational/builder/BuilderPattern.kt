package com.sargis.khlopuzyan.designpatterns.creational.builder

private fun main() {
    val builderPattern = Hamburger
        .Builder()
        .cheese(false)
        .onions(false)
        .build()
}

private class Hamburger private constructor(
    val cheese: Boolean,
    val beef: Boolean,
    val onions: Boolean,
) {
    class Builder {
        private var cheese: Boolean = true
        private var beef: Boolean = true
        private var onions: Boolean = true

        fun cheese(param: Boolean): Builder {
            cheese = param
            return this
        }

        fun beef(param: Boolean): Builder = this.apply {
            beef = param
        }

        fun onions(param: Boolean): Builder = apply {
            onions = param
        }

        fun build(): Hamburger = Hamburger(cheese, beef, onions)
    }
}