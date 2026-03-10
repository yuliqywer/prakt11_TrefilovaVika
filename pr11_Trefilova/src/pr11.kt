fun main() {
    println("Дни недели")
    println("Введите день недели на английском: ")
    val today = readLine()
    try {
        val day = Day.valueOf(today.toString())
        println("Сегодня: ${day.name}")
        println("По-русски: ${day.getRussianName()}")
        println("Выходной? ${if (day.isWeekend()) "Да" else "Нет"}")
        println("Номер дня: ${day.getDayNumber()}")
        println("Следующий день: ${day.getNextDay()}")
    }
    catch (e:IllegalArgumentException){
        println("Ошибка, дня '$today' не существует")
    }
    println()
    println("Цвета радуги")
    println("Введите цвет на английском: ")
    val colorInput = readLine()
    try {
        val color = Color.valueOf(colorInput.toString())
        println("Цвет: ${color.name}")
        println("По-русски: ${color.getRussianName()}")
        println("Номер цвета: ${color.getColorNumber()}")
        println("Hex-код: ${color.getHexCode()}")
        println("Теплый цвет? ${if (color.isWarmColor()) "Да" else "Нет"}")
    }
    catch (e:IllegalArgumentException){
        println("Ошибка, цвета '$colorInput' не существует")
    }

    println()
    println("Статус пиццы")
    println("Доступные статусы: ORDER_RECEIVED, PREPARING_DOUGH, ADDING_INGREDIENTS, BAKING, READY, DELIVERED")
    println("Введите статус на английском: ")
    val statusInput= readLine()
    try {
        val status = PizzaCookingStatus.valueOf(statusInput.toString())
        println("Статус: ${status.name}")
        println("По-русски: ${status.getRussianName()}")
        println("Прогресс приготовления: ${status.getProgressPercentage()}")
        println("Следующий статус: ${status.getNextStatus().name}")
        println("Заказ готов? ${if (status.canBeDelivered()) "Да" else "Нет"}")
    }
    catch (e:IllegalArgumentException){
        println("Ошибка, статуса '$statusInput' не существует")
    }
}