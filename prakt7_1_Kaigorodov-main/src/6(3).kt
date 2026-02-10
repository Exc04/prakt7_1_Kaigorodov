import java.lang.NumberFormatException
import kotlin.math.*
fun main()
{
    try {
        var x: Double
        println("Введите число x: ")
        x = readln().toDouble()


        if (x == 0.0) {
            println("Ошибка: x не может быть равен 0")
            return
        }

        if (x <= 0) {
            println("Ошибка: логарифм определен только для x > 0")
            return
        }

        val numerator = sqrt(abs(x)) * ln(x * x)

        val znam = -5.0 / (4 * x) + exp(x / 2)



        val result = numerator / znam


        println("Результат: $result")




    }
    catch(e:NumberFormatException)
    {
        println("Неверный формат записи")
    }
}