import java.lang.NumberFormatException

fun main(){
    try {
        var name: Int
        println("Введите имя")
        name = readln()!!.toInt()
        var n=1
        name=name/7
        println("привет, меня зовут")
    }
    catch(e:NumberFormatException){
        println("Неверный формат")
    }
}