package basic

fun main() {
    helloWorld()
    println(add(1, 2))
}

fun helloWorld() : Unit { // Unit = void 생략가능
    val name = "Eric"
    println("Hello World! ${name}")
}

// 함수
fun add(a: Int, b: Int) : Int {
    return a + b
}
