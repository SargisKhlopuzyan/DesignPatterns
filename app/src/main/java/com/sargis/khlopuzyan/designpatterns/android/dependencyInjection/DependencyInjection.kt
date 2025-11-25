package com.sargis.khlopuzyan.designpatterns.android.dependencyInjection

private fun main() {
    val engine = Engine()
    val car = Car(engine)
    car.start()
}

class Car(
    private val engine: Engine
) {
    fun start() {
        engine.start()
    }
}

class Engine {
    fun start() {}
}