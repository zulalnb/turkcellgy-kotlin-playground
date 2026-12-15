fun main() {
    val points = intArrayOf(34, 45, 64, 44, 3, 100, 55)

    var res = calculatePoints(points)

    println("En düşük puan: ${res.first}")
    println("En yüksek puan: ${res.second}")
}

fun calculatePoints(points: IntArray): Pair<Int, Int> {
    var minPoint = points[0]
    var maxPoint = points[0]

    for (point in points) {
        if (point < minPoint) {
            minPoint = point
        } else if (point > maxPoint) {
            maxPoint = point
        }
    }

    return Pair(minPoint, maxPoint)
}
