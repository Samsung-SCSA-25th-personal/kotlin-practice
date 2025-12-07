package basic

fun main() {
    nullCheck()
    let()
}

fun nullCheck() {
    // NPE : Null Pointer Exception
    var name = "eric"
    var nullName : String? = null // ?를 사용하기 위해서는 타입이 필요하다
    var nameInUpperCase = name.uppercase()
    var nullnameInUpperCase = nullName?.uppercase() // null이 아니면 대문자 변환

    // ?: Elvis Operator -> null이면 다음 것을 출력하세요
    val lastName : String? = null
//    val lastName = "Shim"
    val fullName = name + " " + (lastName ?: "No lastName")
    println(fullName)
}

// !! notnull 단언 연산자
// 정말 확실한 경우에만 사용하세요. NPE 위험성
fun ignoreNulls(str : String?) {
    val mNotNull : String = str!!
    val upper = mNotNull.uppercase()
    println(upper)
}

fun let() {
    /**
     * ?연산자와 함께 사용하여, 객체가 null이 아닐 때만 특정 코드를 실행하고 싶을 때 사용
     *  let 블록 안에서만 사용할 변수를 선언하여 코드의 가독성을 높일 수 있습니다.
     */
    val email : String? = "eric1234@gmail.com"
    email?.let {
        println("my email is ${email}")
    }
    /**
     * let 함수는 자신을 호출한 객체를 람다(lambda) 함수의 인자로 전달하며,
     * 람다 안에서는 it이라는 이름으로 이 객체에 접근할 수 있습니다.
     */
    email?.let {
        println("my email is ${it}")
    }
}
