//package characters
//
//class Boss (
//    name : String,
//    hp : Int,
//    sti : String,
//    val phaseCount: Int = 3,
//    val isFinalBoss : Boolean = false
//): Enemy(name,hp,sti){
//    fun dropLoot() : String{
//        return  if( isFinalBoss){
//            "Легендарные предметы"
//        }else{
//            "Эпические предметы"
//        }
//    }
//    fun  startPhase(phaseNumber: Int){
//        require(phaseNumber in 1..phaseCount ) {"Неверный носер фазы"}
//        println("$name активирует фазу $phaseNumber")
//    }
//}