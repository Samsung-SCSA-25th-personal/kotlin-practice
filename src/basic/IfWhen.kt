package basic

fun main() {
    max(1, 2)
    println(max2(1, 2))
    checkScore(95)
}

// 조건식
fun max(a: Int, b: Int) : Int {
    return if (a > b) a else b
}

// if expression
fun max2(a: Int, b: Int) = if (a > b) a else b

fun checkScore(score : Int) {
    // 여러상황에서 출력하기
    when (score) {
        in 91..100 -> println("A")
        in 81..90 -> println("B")
        in 71..80 -> println("C")
        else -> println("D")
    }

    // 여러 상황에서의 변수값 정하기 -> when expression
    var grade = when (score) {
        in 91..100 -> "A"
        in 81..90 -> "B"
        in 71..80 -> "C"
        else -> "D"
    }
    println(grade)
}
