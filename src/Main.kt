fun main() {
    // Создаем 3 группы с случайными оценками
    //val group1 = List(20) { List(3) { (2..5).random() } }
    //val group2 = List(20) { List(3) { (2..5).random() } }
    //val group3 = List(20) { List(3) { (2..5).random() } }
    
    val group1 = Array(20) { IntArray(3) { (2..5).random() } }
    val group2 = Array(20) { IntArray(3) { (2..5).random() } }
    val group3 = Array(20) { IntArray(3) { (2..5).random() } }
    // Считаем средние оценки
    //val avg1 = group1.flatten().average()
    //val avg2 = group2.flatten().average()
    //val avg3 = group3.flatten().average()

    
    // asIterable() превращает массив в объект, который можно перебирать (итерировать)
    val avg1 = group1.flatMap { it.asIterable() }.average()
    val avg2 = group2.flatMap { it.asIterable() }.average()
    val avg3 = group3.flatMap { it.asIterable() }.average()

    // Находим лучшую группу
    val best = maxOf(avg1, avg2, avg3)
    val bestGroup = when (best) {
        avg1 -> 1
        avg2 -> 2
        else -> 3
    }

    // Выводим результат
    println("Лучшая группа: $bestGroup")
    println("Средний балл: ${"%.1f".format(best)}")




    // Рост 22 учеников класса
    val heights = listOf(5, 6, 7, 8, 9, 6, 5, 7, 8, 6, 7, 5, 6, 7, 8, 9, 6, 7, 5, 6, 7, 8)

    // Максимальный рост для проверки
    val maxHeight = 7

    // Считаем учеников с ростом <= 7
    val count = heights.count { height -> height <= maxHeight }

    // Выводим результат
    println("Учеников с ростом не больше $maxHeight: $count")
}
