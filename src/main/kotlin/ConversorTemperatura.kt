fun main() {
    println("seleccione la opcion de conversion que desea realizar")
    println("1. Celsius a Fahrenheit")
    println("2. Fahrenheit a Celsius")
    val option = readLine()!!.toInt()
    println("Ingrese la temperatura a convertir")
    val initialMeasurent = readLine()!!.toDouble()
    val initialUnit = when (option) {
        1 -> "Celsius"
        2 -> "Fahrenheit"
        else -> "Invalid option"
    }

    printFinalTemperature(initialMeasurent, initialUnit, "Fahrenheit",) { it * 1.8 + 32 }
}

fun printFinalTemperature(
    initialMeasurent: Double,
    initialUnit: String,
    finalUnit: String,
    conversionFormula: (Double) -> Double
) {
    val finalMeasurent = String.format("%.2f", conversionFormula(initialMeasurent)) //two decimal places
    println("$initialMeasurent degrees $initialUnit is $finalMeasurent degree $finalUnit.")
}