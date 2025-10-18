import characters.Hero
import characters.Enemy
import world.Quest
import world.Contract
import world.Guild
import magic.Spell
import items.Item

fun main() {
    // Создание объектов через конструкторы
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
    val goblin = Enemy(name = "Гоблин", hp = 30, element = "Земля")

    // Квесты
    val quest1 = Quest(
        title = "Охота на гоблинов",
        duration = 2,
        reward = 3400,
        difficulty = "лёгкий"
    )

    val quest2 = Quest(
        title = "Побег из РЕХАБА",
        duration = 20,
        reward = 777666,
        difficulty = "сложный"
    )

    // Заклинания
    val fireWall = Spell(
        name = "Огненная Стена",
        width = 5,
        height = 3,
        symbol = "\uD83D\uDD25"
    )

    // Товары
    val sword = Item(name = "Меч", price = 45000)

    // Контракты
    val contract = Contract(
        clientName = "Барыга",
        taskDescription = "ИДЕТ КАРАВАН ИЗ ИРАНА",
        reward = 1500,
        isUrgent = true
    )

    // Гильдия
    val guild = Guild(name = "Гильдия", specialization = "Исследования")

    // Принты

    // Герои
    naruto.showStats()
    kakashi.showStats()

    // Квесты
    quest1.printInfo()
    quest2.printInfo()

    // Заклинания
    fireWall.cast()

    // Предметы
    sword.displayInfo()

    // Контракты
    contract.printContractInfo()

    // Гильдтя
    guild.showInfo()

    println("Квест сложный? ${quest2.isHard()}")
    println("Золото в час : ${quest1.goldPerHour()}")
    println("Герой жив? ${naruto.isAlive()}")
    println("Враг сильный? ${orochimaru.isStrong()}")
    println("Уровень угрозы гоблина: ${goblin.getThreatLevel()}")
    println("Площадь заклинания: ${fireWall.area()}")
    println("Описание заклинания: ${fireWall.description()}")
    naruto.castSpellOn(enemy = orochimaru, spellName = "Расенган", damage = 30)
    naruto.canAcceptQuest(quest1)
    naruto.canAcceptQuest(quest2)
}