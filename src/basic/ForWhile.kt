package basic

fun main() {
    myForLoop()
}

// 반복문
fun myForLoop() {
    // 기본 for문 - 많이 씀
    var sum = 0
    for (i in 1..10 step 2) {
        println(i)
        sum += i
    }
    println(sum)

    // downTo 거꾸로
    for (i in 10 downTo 1) {
        println(i)
    }

    // 향상된 for문 - 많이 씀
    val students = arrayListOf<String>("Eric", "Kim", "Lee")
    for (name in students) {
        println(name)
    }

    // 파이썬의 enumerate 같은 것
    for ((index, name) in students.withIndex()) {
        println("${index + 1}번째 학생 이름은 ${name}")
    }

    // while문
    var index = 1
    while (index <= 10) {
        println("current i = ${index}")
        index++
    }
}

