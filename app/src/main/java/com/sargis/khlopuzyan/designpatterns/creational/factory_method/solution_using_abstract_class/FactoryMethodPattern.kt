package com.sargis.khlopuzyan.designpatterns.creational.factory_method.solution_using_abstract_class

private fun main() {
    val carFactory: VehicleFactory = CarFactory()
    val car: Vehicle = carFactory.createVehicle()
    car.start()

    val bikeFactory: VehicleFactory = BikeFactory()
    val bike: Vehicle = bikeFactory.createVehicle()
    bike.start()
}

// 1. Solution using Abstract Class
private abstract class Vehicle {
    abstract fun start()
}

// Concrete Products
private class Car : Vehicle() {
    override fun start() {
        println("This is Concrete Product A.")
    }
}

private class Bike : Vehicle() {
    override fun start() {
        println("This is Concrete Product B.")
    }
}

// Abstract Factory Class
private abstract class VehicleFactory {
    abstract fun createVehicle(): Vehicle
}

// Concrete Factory
private class CarFactory : VehicleFactory() {
    override fun createVehicle(): Vehicle {
        return Car()
    }
}

private class BikeFactory : VehicleFactory() {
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