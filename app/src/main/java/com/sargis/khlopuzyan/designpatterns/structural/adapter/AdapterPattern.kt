package com.sargis.khlopuzyan.designpatterns.structural.adapter


private fun main() {
    val client = Client()
    val printer = PrinterAdapter()
    client.clientCode(printer)
}

// Adapter
class PrinterAdapter : Printer {

    private val legacyPrinter = LegacyPrinter()

    override fun print() {
        legacyPrinter.printDocument()
    }
}

class LegacyPrinter {
    fun printDocument() {
        println("Legacy Printer is printing a document.")
    }
}

// Client Code
interface Printer {
    fun print()
}

class Client {
    fun clientCode(printer: Printer) {
        printer.print()
    }
}