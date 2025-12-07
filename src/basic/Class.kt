package basic

fun main() {
    val human = Human("Eric") // new 필요없음
    human.eating()
    println("This human's name is ${human.name}")

    val stranger = Human()
    println("This human's name is ${stranger.name}")

    val sister = Human("Jenny", 10)
    println("This human's name is ${sister.name}, and ${sister.age} years old")
}

// 클래스
// open을 해야 상속가능
open class Human(val name : String = "Anonymous") {
    // 클래스 옆에 ()는 생성자 역할을 한다. = 기본값 -> 주 생성자

    // 보조 생성자의 프로퍼티는 직접 설정해야 함.
    val age : Int? = null
    /**
     * 생성자 오버로딩 -> 보조 생성자
     * Kotlin의 규칙상, 모든 보조 생성자는 직간접적으로 반드시 주 생성자를 호출해야 합니다.
     * 그 이유는 객체가 생성될 때 주 생성자에 정의된 핵심 프로퍼티(name)가 반드시 초기화되어야 하기 때문입니다.
     *
     * - 주 생성자에 포함된 필드가 무조건 보조 생성자에 포함되어야 한다는 의미!
     */
    constructor(name : String, age : Int) : this(name) {
        println("My name is ${name}, and ${age} years old")
    }

    // 초기 세팅
    init {
        println("${name} is created")
    }

    // override 위해서는 open
    open fun eating() {
        println("Eating")
    }
}

