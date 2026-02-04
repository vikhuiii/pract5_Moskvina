fun main(){
    var a=readln()!!.toInt()
    var b=readln()!!.toInt()
    if (a>b){a=a+1}
    else if (b>a){b=b+1}
    else {a=a*a*a}
    println("первое число: $a \n второе число: $b")
}