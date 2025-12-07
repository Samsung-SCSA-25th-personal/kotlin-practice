package basic

fun main() {
    myArray()
    myList()
    myMutableList()
}

// Array -> 사이즈 고정
fun myArray() {
    val arr = arrayOf(1, 2, 3, 4, 5)
    println(arr[2])
}

// List -> 사이즈 고정 + 값 변경 불가 (인덱스로 값 조회`get`만 가능)
fun myList() {
    val list = listOf(1, 2, 3, 4, 5)
    println(list[2])
}

// Mutable List -> 모두 가능 `basic.add`, `remove`, `set`
// ArrayList 대표적인 예시
fun myMutableList() {
    val list = arrayListOf<Int>(1, 2, 3, 4, 5)
    list.add(6)
    list.remove(2)
    list.set(3, 7)
    println(list)
}
