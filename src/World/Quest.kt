//package World
//package World.QuestType
//class Quest (
//    title : String,
//    var duration : Int,
//    reward : Int,
//    var difficulty: String,
//    val questType: QuestType
//): Mission(title, reward){
//    fun  printInfo(){
//        println("Названия квеста ${this.title} Время выполнения ${this.duration } Награда ${this.reward } Уровень сложности ${this.difficulty}" )
//        println(" Тип квеста ${questType.description}")
//    }
//      fun isHard(): Boolean{
//            return  difficulty.lowercase() == "сложный"
//      }
//
//    fun gold():Int{
//        if(duration == 0) return  0
//        return reward / duration
//    }
//
//    override fun describe(){
//        println("Квест $title на $duration часов Сложность $difficulty Награда $reward золотых")
//        println(" Тип квеста ${questType.description}")
//    }
//    fun goldPerHour(): Int {
//        require(duration >= 0){"Дальность не может быть отрицательной"}
//        return if ( duration == 0 ) 0 else reward / duration
//    }
//    fun  init(title: String, duration: Int, reward: Int, difficulty: String){
//        this.duration = duration
//        this.difficulty = difficulty
//    }
//    fun questtyoe(){
//        if (questType == EXPLORE){
//            println("$questType")
//        }
//    }
    //}
