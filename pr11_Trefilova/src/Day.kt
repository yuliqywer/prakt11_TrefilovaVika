enum class Day {
    MONDAY, TUESDAY, WEDNESDAY, THURSDAY, FRIDAY, SATURDAY, SUNDAY;
    fun isWeekend(): Boolean {
        return this == SATURDAY || this == SUNDAY
    }
    fun getRussianName(): String {
        return when (this) {
            MONDAY -> "Понедельник"
            TUESDAY -> "Вторник"
            WEDNESDAY -> "Среда"
            THURSDAY -> "Четверг"
            FRIDAY -> "Пятница"
            SATURDAY -> "Суббота"
            SUNDAY -> "Воскресенье"
        }
    }
    fun getDayNumber(): Int {
        return ordinal + 1
    }

    fun getNextDay(): Day {
        return values()[(ordinal + 1) % values().size]
    }
}