import java.lang.NumberFormatException

fun main()
{
    try {
        var M: Int
        println("Введите номер первого члена арифметической прогрессии (M): ")
        M = readln().toInt()

        var N: Int
        println("Введите номер второго члена арифметической прогрессии (N): ")
        N = readln().toInt()

        var aM: Double
        println("Введите значение члена с номером $M (a$M): ")
        aM = readln().toDouble()

        var aN: Double
        println("Введите значение члена с номером $N (a$N): ")
        aN = readln().toDouble()

        if (M == 0 || N == 0) {
            println("M или N не может быть равен нулю")
            return
        }

        if (M >= N) {
            println("M должно быть меньше N")
            return
        }


        var count = N - M + 1
        var sum = (aM + aN) * count / 2.0

        println("Сумма членов с номерами от $M до $N: $sum")




    }
    catch(e:NumberFormatException)
    {
        println("Неверный формат записи")
    }
}