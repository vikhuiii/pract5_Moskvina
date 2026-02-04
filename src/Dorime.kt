import java.lang.NumberFormatException

fun main(){
    try {
        println("введите значение x")
        val x = readln()!!.toDouble()
        val res=when{
            x>3.6->45*(x*x)+5
            else->(5*x)/(10*(x*x)+1)
        }
        if (res==0.0) println("Ошибка")
       else println("F($x)=$res")
    }
    catch(e:NumberFormatException){
        println("Неверный формат")
    }
}