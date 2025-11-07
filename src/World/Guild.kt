//package World
//
//fun  main(){
////    val quest = Quest("Поиск артефакта", 3, 800,  difficulty = "Средний")
////    val contract = Contract("Защита каравана", "Гильдия купцов", "Охрана шоуза", 1200)
////    val specialOp = SpecialOperation("Операция тень", 2500, 2, true)
////
////    println("++Информация о квесте++")
////    println("Название : ${quest.title} | Награда ${quest.reward}")
////
////    println("Информация о кантракте")
////    println("Названия ${contract.title} | Заказчик: ${contract.clienName}")
////
////    println("Информация о спецоперации")
////    println("Название ${specialOp.title}")
////    specialOp.showRewerd()
////
////    val Mission = listOf<Mission>(
////        Quest("охота на мочтров" , 3 , 600),
////        SpecialOperation("Ночной рейд", 1500 , requiredClearance = 2 , true),
////        Contract("Сопровождение каравана" , "Гильдия Торгоцев", "Доставить груз через лес", 800, true)
////    )
////
////    for (i in Mission){
////        i.describe()
////        println("Высокая награда? ${if (i.isHighReward()) "Да" else "Нет"}")
////        println()
////    }
//
//    val escortQuest = Quest(
//        title = "Сопроводи торговца до дереани",
//        duration = 4,
//        reward = 120,
//        difficulty = "Средний",
//        questType = QuestType.ESCORT
//    )
//    escortQuest.printInfo()


//Самостоятельные задания
//    val escortQuest2 = Quest(
//        title = "Вызови 3 - х духов",
//        duration = 5,
//        reward = 120,
//        difficulty = "Средний",
//        questType = QuestType.EXPLORE
//    )
//   escortQuest2.printInfo()
//   escortQuest2.describe()
//    val escortQuest3 = Quest(
//        title = "Вызвать специальные сапожки",
//        duration = 3,
//        reward = 122,
//        difficulty = "Средний",
//        questType = QuestType.DELIVERY
//    )
//   escortQuest3.printInfo()
//   escortQuest3.describe()
//}