import kotlin.math.sqrt
import java.time.LocalDate

//Класс-родитель
open class Trapezoid(protected val lowerBase: Int, protected val upperBase: Int) {

    open fun info(): String =
        "Нижнее основание: $lowerBase\n" +
                "Верхнее основание: $upperBase"

    fun semiSum(): Double = (lowerBase + upperBase) / 2.0
}

//Класс-потомок
class TriangularPrism(
    lowerBase: Int,
    upperBase: Int,
    private val height: Int
) : Trapezoid(lowerBase, upperBase) {

    override fun info(): String =
        super.info() + "\nВысота призмы: $height"

    fun sumOfEdges(): Double {
        val a = lowerBase.toDouble()
        val b = upperBase.toDouble()
        val c = sqrt(a * a + b * b)
        return 2 * (a + b + c) + 3 * height
    }
}



// Класс 1-го уровня
open class Spectacle(
    protected val name: String,
    protected val n1: Int,
    protected val n2: Int
) {

    open fun quality(): Double {
        if (n1 == 0) return Double.NaN
        return (n2 - n1).toDouble() / n1
    }

    open fun info(): String =
        "Название: $name\n" +
                "Зрителей в начале (n1): $n1\n" +
                "Зрителей в конце (n2): $n2"
}

// Класс 2-го уровня (потомок)
class Play(
    name: String,
    n1: Int,
    n2: Int,
    private val year: Int
) : Spectacle(name, n1, n2) {

    override fun quality(): Double {
        val t = LocalDate.now().year
        val q = super.quality()
        if (q.isNaN()) return Double.NaN
        return q * (t - year + 1)
    }

    override fun info(): String =
        super.info() + "\nГод написания пьесы (P): $year"
}

fun main() {
    // Родитель
    print("Нижнее основание трапеции: ");
    val l = readLine()!!.toInt()
    print("Верхнее основание трапеции: ");
    val u = readLine()!!.toInt()
    val trap = Trapezoid(l, u)
    println("\n=== Трапеция ===")
    println(trap.info())
    println("Полу-сумма оснований: ${trap.semiSum()}")

    // Потомок
    print("\n1-й катет: ");
    val a = readLine()!!.toInt()
    print("2-й катет: ");
    val b = readLine()!!.toInt()
    print("Высота призмы: ");
    val h = readLine()!!.toInt()
    val prism = TriangularPrism(a, b, h)
    println("\n=== Прямоугольная треугольная призма ===")
    println(prism.info())
    println("Сумма всех рёбер: ${"%.2f".format(prism.sumOfEdges())}")



    // Спектакль (класс 1-го уровня)
    print("Название: "); var name = readLine()!!.trim()
    print("n1 = "); val n1 = readLine()!!.toInt()
    print("n2 = "); val n2 = readLine()!!.toInt()
    val s = Spectacle(name, n1, n2)
    println("\n=== Спектакль ===")
    println(s.info())
    println("Q = ${"%.4f".format(s.quality())}")

    // Пьеса (класс 2-го уровня)
    print("\nГод написания пьесы (P): "); val year = readLine()!!.toInt()
    val p = Play(name, n1, n2, year)
    println("\n=== Пьеса ===")
    println(p.info())
    println("Qp = ${"%.4f".format(p.quality())}")
}