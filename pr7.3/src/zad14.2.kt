import kotlin.math.*
fun main()
{
    println("ведите a,b,c")
    var(a,b,c) = readln().split(" ").map {it.toDouble()}
    println("уравнение: ${a}x^4+${b}x^2+${c} =0")
    var d = b*b-4*a*c
    when
    {
        a== 0.0 && b==0.0 && c==0.0 -> println("х-любое число")
        a==0.0 && b==0.0 -> println("нет решений")
        a==0.0 ->
        {
            var t = -c/b
            when
            {
             t<0 -> println("нет корней")
             t==0.0 -> println("х = 0")
             else -> println("x1 = ${sqrt(t)}, x2 = ${-sqrt(t)}")
            }
        }
        d<0 -> println("корней нет")
        d ==0.0 ->
        {
            var t = -b/(2*a)
            when
            {
                t <0 ->println("нет корней")
                t==0.0 -> println("х = 0")
                else -> println("x1 = ${sqrt(t)}, x2 = ${-sqrt(t)}")
            }
        }
        else ->
        {
            var t1 = (-b+sqrt(d))/(2*a)
            var t2 = (-b+sqrt(d))/(2*a)
            println("корни: ")
            if(t1>=0)
            {
               if(t1>0) println("${sqrt(t1)}, ${-sqrt(t1)}")
               else print("0")
            }
            if(t2 >=0 && t2!= t1)
            {
                if(t2>0) println("${sqrt(t2)}, ${-sqrt(t2)}")
                else print("0")
            }
            if(t1<0 && t2<0) println("нет корней")
        }
    }
}