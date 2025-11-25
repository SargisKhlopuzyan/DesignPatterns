package com.sargis.khlopuzyan.designpatterns.creational.factory_method.solution_using_interface

//2. Solution using Interface
private fun main() {
    val carFactory: VehicleFactory = CarFactory()
    val car = carFactory.createVehicle()
    car.start()

    val bikeFactory: VehicleFactory = BikeFactory()
    val bike = bikeFactory.createVehicle()
    bike.start()
}

// Vehicle Interface
private interface Vehicle {
    fun start()
}

// Concrete Vehicle
private class Car : Vehicle {
    override fun start() {
        println("This is Concrete Product A.")
    }
}

private class Bike : Vehicle {
    override fun start() {
        println("This is Concrete Product B.")
    }
}

// Factory Interface
private interface VehicleFactory {
    fun createVehicle(): Vehicle
}

// Concrete Factory
private class CarFactory : VehicleFactory {
    override fun createVehicle(): Vehicle {
        return Car()
    }
}

private class BikeFactory : VehicleFactory {
    override fun createVehicle(): Vehicle {
        return Bike()
    }
}

// 2nd method

private class VehicleFactory2 {
    fun createVehicle(type: String): Vehicle {
        return when (type) {
            "car" -> Car()
            "bike" -> Bike()
            else -> throw IllegalArgumentException()
        }
    }
}