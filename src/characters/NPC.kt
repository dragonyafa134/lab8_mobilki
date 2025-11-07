//package characters
//
//import World.Quest
//
//class NPC (
//    name : String,
//    hp : Int = 100,
//    sti : String = "Нейтральный",
//    val faction : String = "Городские жители",
//    val hasQuest: Boolean = false): GameCharacter (name,hp, sti){
//    fun giveQuest() : String{
//        return  if (hasQuest){
//            "$name прдлагает вам квест"
//        }else{
//            "$name не имеет заданий для вас"
//        }
//    }
//    fun trade(){
//        println("$name открыл торговлю")
//    }
//}