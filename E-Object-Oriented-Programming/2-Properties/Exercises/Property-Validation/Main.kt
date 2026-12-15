fun main() {
    var square = Square()
    square.edge = -1f
    println(square.edge)

    square.edge = 110f
    println(square.edge)
}

class Square {
    var edge: Float = 0.0f
        get() {
            return field
        }
        set(newEdge) {
            if (newEdge > 0) {
                field = newEdge
            } else {
                field = 0f
            }
        }

    var perimeter: Float = 0.0f
        get() {
            return edge * 4
        }
        private set
}
