//package World
//
//class SpecialOperation (
//    title : String,
//    reward : Int,
//    val requiredClearance : Int,
//    val isCover : Boolean
//) : Mission(title, reward){
//    fun showRewerd(){
//        println("Требуемый допуск: $requiredClearance")
//        println("Режим секрктности ${if (isCover) "Сщвершенно секретно" else "Обычный"}")
//    }
//
//    override fun describe() {
//        println("Специальность $title Уровень допуска $requiredClearance режим  ${if (isCover) "секрктно " else "Открыто" } Нагарада $reward")
//    }
//}