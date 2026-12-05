class Session {
    lateinit var token: String

    val id: Int by lazy {
        println("creating id")
        7
    }

    fun status(): String = if (::token.isInitialized) "token=$token" else "no token"
}

fun main() {
    val s = Session()
    println(s.status())

    s.token = "abc"
    println(s.status())

    println(s.id + 1)
    println(s.id)
}
