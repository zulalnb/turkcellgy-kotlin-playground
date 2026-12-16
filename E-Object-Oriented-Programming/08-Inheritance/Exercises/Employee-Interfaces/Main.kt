
fun main() {

}

// Çalışanlar için standart
interface IEmployee {
    var employeeNumber: Int
    var firstName: String
    var lastName: String

    fun takeLeave()
}

// Yöneticiler için standart
interface IManager : IEmployee {
    fun supervise()
}

class Employee : IEmployee {

    override var employeeNumber: Int = 0

    override var firstName: String = ""
        get() = field
        set(value) {
            field = value
        }

    override var lastName: String = ""
        get() = field
        set(value) {
            field = value
        }

    override fun takeLeave() {}
}

class Manager : IManager {

    override fun supervise() {}

    override var employeeNumber: Int = 0

    override var firstName: String = ""
        get() = field
        set(value) {
            field = value
        }

    override var lastName: String = ""
        get() = field
        set(value) {
            field = value
        }

    override fun takeLeave() {}
}
