//package characters
//import World.Quest
//class Trader (
//    val name : String,
//    private val quests : MutableList<Quest> = mutableListOf()
//){
//    fun showAvailableQuest(){
//        println("Доступные квесты от $name")
//        quests.forEachIndexed { index, quest ->
//            println("${index+1} ${quest.title} (${quest.questType.description}) - Награда ${quest.reward} золото")
//        }
//    }
//    fun giveQuest(index : Int) : Quest{
//        return  quests[index - 1]
//    }
//    fun addQuest(quest: Quest) {
//        quests.add(quest)
//        println("Квест ${quest.title} добавлен в список $name" )
//    }

//Самостоятельна работа
//val file = File("quest.txt")
//        println("\n ===Выбор действий===")
//        println("1 - Добавить квест")
//        println("2 - Показать все квесты")
//        println("3 - Взять квест ( удалить из  списка) ")
//        println("0 - Выход)
//        println("Выберите действия ")
//        when (readln()){
    //        "1" -> {
    //            println("Введите новую квест")
    //            val task = readln()
    //            file.appendText("\n$task\n")
    //            println("Введите длительность")
//                val task1 = readln()
//                file.appendText("\n$task1\n")
//                println("Введите награду")
//                val task2 = readln()
//                file.appendText("\n$task2\n")
//                println("Сложность")
//                val task3 = readln()
//                file.appendText("\n$task3\n")
    //        }
    //        "2" -> {
    //            println("Показать все квесты")
    //            if (file.exists() && file.readLines().isNotEmpty()){
    //                file.readLines().forEachIndexed { index, task ->
    //                    println("${index + 1} $task")
    //                }
    //            }else{
    //                println("Список задач пустеет")
    //            }
    //        }
    //        "3" -> {
    //            val tasks = file.readLines().toMutableList()
    //            if (tasks.isEmpty()) {
    //                println("Взять квест")
    //            } else {
    //                println("Задачи для удаления ")
    //                tasks.forEachIndexed {  index, task ->
    //                    println("${index + 1} $task")
    //                }
    //                println("Введите номер квеста для удаления")
    //                val num = readln().toIntOrNull()
    //                if(num == null || num !in 1..tasks.size){
    //                    println("Некорреектный номер")
    //                }else{
    //                    val removed = tasks.removeAt(num-1)
    //                    file.writeText("")
    //                    tasks.forEach { file.appendText("$it\n") }
    //                    println("Задача \"$removed\" удалена" )
    //                }
    //            }
    //        }
    //        "0" -> {
    //            println("Выход из программы")
    //        }
    //        else -> println("Некорректный ввод")
    //    }
//        println("Квест $task")
//}