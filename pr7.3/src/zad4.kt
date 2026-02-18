import kotlin.math.sqrt
fun main()
{
    println("введите сторону a: ")
    var a = readLine()!!.toDouble()
    println("введите сторону b: ")
    var b = readLine()!!.toDouble()
    println("введите сторону c: ")
    var c = readLine()!!.toDouble()
when
{
    a<=0 ->return
    b<=0 ->return
    c<=0 ->return
    a+b>c && a+c>b && b+c>a ->
        {
        var p = (a+b+c)/2
        var s = sqrt(p*(p-a)*(p-b)*(p-c))
        var ha = 2*s/a
        println("высота а = $ha")
        }
    else -> println("треугольник с такими сторонами не существует")
}
}