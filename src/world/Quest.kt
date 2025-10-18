package world

class Quest(
    val title: String,
    val duration: Int,
    val reward: Int,
    val difficulty: String
) {
    fun printInfo() {
        println("Название квеста: $title | Время выполнения: $duration ч | Награда: $reward золотых | Уровень сложности: $difficulty")
    }

    fun isHard(): Boolean {
        return difficulty.lowercase() == "сложный"
    }

    fun goldPerHour(): Int {
        require(value = duration >= 0 && reward >= 0) { "Длительность и награда не могут быть отрицательными!" }
        if (duration == 0) return 0
        return reward / duration
    }
}