package com.sargis.khlopuzyan.designpatterns.creational.singleton

class Singleton private constructor() {

    companion object {
        var instance: Singleton? = null

        fun createInstance(): Singleton {
            if (instance == null) {
                synchronized(this) {
                    if (instance == null) {
                        instance = Singleton()
                    }
                }
            }
            return instance!!
        }
    }
}