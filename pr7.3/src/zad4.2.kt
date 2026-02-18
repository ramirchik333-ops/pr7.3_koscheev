import kotlin.math.*
fun main()
{
    println("введти x, y, z")
    var(x,y,z) = readln().split(" ").map {it.toDouble()}
    var result = when{
        x<0 -> min(z,max(x,y))
        y>0 -> max(z, min(x,y))
        else -> Double.NaN
    }
    println("результат: $result")
}
