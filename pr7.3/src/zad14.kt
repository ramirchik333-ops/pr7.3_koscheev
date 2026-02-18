fun main()
{
    println("введите четырехзначное число: ")
    var number = readLine()!!.toInt()
when
{
    number == null ->{println("введи число")
        return}
    number in -1000..-9999->{
        var a = number/1000
        var b = (number/100)%10
        var c = (number/10)%10
        var d = number%10
        var sum = a+b+c+d
        println("сумма цифр числа $number = $sum")
    }
    number in 1000..9999 -> {
        var a = number/1000
        var b = (number/100)%10
        var c = (number/10)%10
        var d = number%10
        var sum = a+b+c+d
        println("сумма цифр числа $number = $sum")
    }
    else ->println("число должно быть четырехзначным")
}
}
