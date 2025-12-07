package basic

fun main() {
    val korean = Korean("Kim")
    korean.eating()
}

class Korean(name : String) : Human(name) {
    // 상속 클래스 뒤에 (:)
    // 주 생성자를 받아줘야 함

    override fun eating() {
        super.eating()
        println("Eating Kimchi")
    }
}
