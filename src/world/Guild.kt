package world

class Guild(
    val name: String,
    val specialization: String
) {
    fun showInfo() {
        println("Гильдия: $name, Специализация: $specialization")
    }
}