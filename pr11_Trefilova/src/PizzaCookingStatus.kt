enum class PizzaCookingStatus {
    ORDER_RECEIVED, PREPARING_DOUGH, ADDING_INGREDIENTS, BAKING, READY, DELIVERED;
    fun getRussianName(): String {
        return when (this) {
            ORDER_RECEIVED -> "Заказ получен"
            PREPARING_DOUGH -> "Готовим тесто"
            ADDING_INGREDIENTS -> "Добавляем ингредиенты"
            BAKING -> "Выпекаем"
            READY -> "Готово"
            DELIVERED -> "Доставлено"
        }
    }
    fun getProgressPercentage(): Int {
        return when (this) {
            ORDER_RECEIVED -> 0
            PREPARING_DOUGH -> 20
            ADDING_INGREDIENTS -> 40
            BAKING -> 60
            READY -> 80
            DELIVERED -> 100
        }
    }
    fun getNextStatus(): PizzaCookingStatus {
        val nextOrdinal = ordinal + 1
        return if (nextOrdinal < values().size) values()[nextOrdinal] else this
    }

    fun canBeDelivered(): Boolean {
        return this == READY || this == DELIVERED
    }
}
