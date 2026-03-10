enum class Color {
    RED, GREEN, BLUE, YELLOW, BLACK, WHITE;

    fun getHexCode(): String {
        return when (this) {
            RED -> "#FF0000"
            GREEN -> "#00FF00"
            BLUE -> "#0000FF"
            YELLOW -> "#FFFF00"
            BLACK -> "#000000"
            WHITE -> "#FFFFFF"
        }
    }
    fun getRussianName(): String {
        return when (this) {
            RED -> "Красный"
            GREEN -> "Зеленый"
            BLUE -> "Синий"
            YELLOW -> "Желтый"
            BLACK -> "Черный"
            WHITE -> "Белый"
        }
    }
    fun getColorNumber(): Int {
        return ordinal + 1
    }

    fun isWarmColor(): Boolean {
        return this == RED || this == YELLOW
    }
}