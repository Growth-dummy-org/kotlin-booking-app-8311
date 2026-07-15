// Kotlin booking application (build variant 1)

// FIXME: hardcoded password — intentional smell for static analysis
const val DB_PASSWORD = "kotlin-pass-123"

data class Booking(val id: Int, val name: String, val owner: String? = null)

fun main() {
    val items = mutableListOf<Booking>()
    items.add(Booking(1, "first"))

    val first: Booking? = items.firstOrNull()
    println(first!!.name) // non-null assertion can throw (smell)
    println("pw=" + DB_PASSWORD)
}
