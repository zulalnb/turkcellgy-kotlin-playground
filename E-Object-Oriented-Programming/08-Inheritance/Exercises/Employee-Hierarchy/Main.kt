fun main() {

}

// Base class representing all employees.
open class Employee {
    var employeeNumber: Int
    var firstName: String
    var lastName: String

    constructor(
        employeeNumber: Int,
        firstName: String,
        lastName: String
    ) {
        this.employeeNumber = employeeNumber
        this.firstName = firstName
        this.lastName = lastName
    }
}

// Employee responsible for software development.
class Developer(
    employeeNumber: Int,
    firstName: String,
    lastName: String
) : Employee(employeeNumber, firstName, lastName) {

    var projectName: String? = null
}

// Employee responsible for cleaning and maintenance.
class Cleaner(
    employeeNumber: Int,
    firstName: String,
    lastName: String
) : Employee(employeeNumber, firstName, lastName) {

    var assignedArea: String? = null
}

// Base class for employees with managerial responsibilities.
open class ManagerialEmployee(
    employeeNumber: Int,
    firstName: String,
    lastName: String
) : Employee(employeeNumber, firstName, lastName) {

    var team = arrayListOf<Employee>()
}

// Assistant manager responsible for a specific area.
class AssistantManager(
    employeeNumber: Int,
    firstName: String,
    lastName: String,
    areaOfResponsibility: String
) : ManagerialEmployee(employeeNumber, firstName, lastName) {

    var areaOfResponsibility: String

    init {
        this.areaOfResponsibility = areaOfResponsibility
    }
}

// Manager responsible for a directorate.
class Manager(
    employeeNumber: Int,
    firstName: String,
    lastName: String,
    directorate: String
) : ManagerialEmployee(employeeNumber, firstName, lastName) {

    var directorate: String

    init {
        this.directorate = directorate
    }
}
