fun main(){
    println("Введите число от 0 до 9")
    var x=readln()!!.toInt()
    when(x){
        9->println("Девять")
        8->println("Восемь")
        7->println("Семь")
        6->println("Шесть")
        5->println("Пять")
        4->println("Четыре")
        3->println("Три")
        2->println("Два")
        1->println("Один")
        0->println("Ноль")
        else->println("Чисо не находится в диапазоне 0-9")
    }
}