package characters

fun main() {
    val naruto = Hero(
        name = "Наруто",
        gender = "мужской",
        role = "Шиноби",
        level = 5,
        element = "Ветер",
        hp = 150,
        mp = 200
    )

    val kakashi = Hero(
        name = "Какаши",
        gender = "мужской",
        role = "Шиноби",
        level = 15,
        element = "Молния",
        hp = 250,
        mp = 300
    )

    val orochimaru = Enemy(name = "Орочимару", hp = 350, element = "Ветер")

    naruto.showStats()
    kakashi.showStats()

    naruto.castSpellOn(enemy = orochimaru, spellName = "Расенган", damage = 30)
    naruto.duel(opponent = kakashi)

    // Проверка жив ли герой
    println("Герой жив? ${naruto.isAlive()}")
}