fun main(){
    println("Ведите возраст")
    val age=readln()!!.toInt()
    when(age){
        in 0..2 ->println("Младенец")
        in 3..6->println("Дошкольник")
        in 7..17->println("Школьник")
        in 18..30->println("Молодой")
        in 31..50->println("Взросый")
        in 51..100->println("Старик")
    }
}