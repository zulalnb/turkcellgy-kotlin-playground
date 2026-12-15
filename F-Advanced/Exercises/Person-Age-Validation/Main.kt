fun main() {
    var p = Person("John", "Doe")

    try {
        p.addAge(135)
    } catch (e: Exception) {
        println(e.message)
    }
}

class Person {
    var firstName: String
    var lastName: String

    var age: Int? = null
        get
        private set

    constructor(firstName: String, lastName: String) {
        this.firstName = firstName
        this.lastName = lastName
    }

    fun addAge(age: Int) {
        if (age >= 0 && age <= 120) {
            this.age = age
        } else {
            throw Exception("Yaş 0-120 aralığında olmalıdır.")
        }
    }
}
