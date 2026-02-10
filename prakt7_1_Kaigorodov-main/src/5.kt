import java.lang.NumberFormatException

fun main()
{
    try {
        var N: Int
        println("Введите количество учеников: ")
        N = readln().toInt()
        var A: Double
        println("Введите количество пятерок: ")
        A = readln().toDouble()
        var B: Double
        println("Введите количество четверок: ")
        B = readln().toDouble()
        var C: Double
        println("Введите количество двоек: ")
        C = readln().toDouble()

        if (N <= 0) {
            println("Ошибка: количество учеников должно быть положительным числом")
            return
        }
        if (A < 0) {
            println("Ошибка: количество пятерок не может быть отрицательным")
            return
        }
        if (B < 0) {
            println("Ошибка: количество четверок не может быть отрицательным")
            return
        }
        if (C < 0) {
            println("Ошибка: количество двоек не может быть отрицательным")
            return
        }

        var sum = A+B+C

        if (sum > N)
        {
            println("Сумма пятерок, четверок и двоек не может быть больше количества учеников")
            return
        }

        var troyki = N-sum

        var procent = (troyki/N)*100

        println("Количество троек: ${troyki} - ${procent} % ")




    }
    catch(e:NumberFormatException)
    {
        println("Неверный формат записи")
    }
}