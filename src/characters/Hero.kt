package characters
import world.Quest


class Hero(
    val name: String,
    val gender: String,
    val role: String,
    val level: Int,
    val element: String,
    var hp: Int,
    var mp: Int
) {
    fun showStats() {
        println("Имя: $name | Пол: $gender | Класс: $role | Уровень: $level | Стихия: $element | HP: $hp | MP: $mp")
    }

    fun isAlive(): Boolean {
        return hp > 0
    }

    fun takeDamage(amount: Int) {
        println("$name получает $amount урона")
        hp -= amount
        if (hp < 0) hp = 0
        println("Осталось здоровья: $hp")
    }

    fun attack(enemy: Enemy, damage: Int) {
        println("$name атакует врага ${enemy.name}")
        enemy.takeDamage(damage)
    }

    fun castSpellOn(enemy: Enemy, spellName: String, damage: Int) {
        println("$name кастует '$spellName' против ${enemy.name}")
        if (element == enemy.element) {
            println("Стихии совпадают - урон снижен")
            val reducedDamage = damage / 2
            enemy.takeDamage(reducedDamage)
        } else {
            enemy.takeDamage(damage)
        }
        mp -= 10
        if (mp < 0) mp = 0
        println("Осталось маны: $mp")
    }

    fun duel(opponent: Hero) {
        println("$name вызывает на дуэль ${opponent.name}")
        this.takeDamage(15)
        opponent.takeDamage(15)
        println("Состояние героев после дуэли:")
        this.showStats()
        opponent.showStats()
    }

    fun canAcceptQuest(quest: Quest): Boolean {
        val canAccept = when (quest.difficulty.lowercase()) {
            "лёгкий" -> level >= 1
            "средний" -> level >= 3
            "сложный" -> level >= 5
            else -> false
        }

        if (canAccept) {
            println("$name может принять квест «${quest.title}»!")
        } else {
            println("$name не может принять квест «${quest.title}». Требуется более высокий уровень.")
        }

        return canAccept
    }
}