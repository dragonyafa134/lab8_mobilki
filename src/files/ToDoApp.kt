//package files
//
//import java.io.File
//
//fun main(){
////    val file = File("demo.txt")
////    println("Создаем или перезаписываем файл..")
////    file.writeText("Привет")
////    println("Текущее содержимое файла")
////    println(file.readText())
////
////    println("Добавим новую строку с помощию appendText...")
////    file.appendText("\nЭто новая строка\n ")
////    println("Строка добавлена")
////    println("Текущее содержимое файла")
////    println(file.readText())
//
////    val file = File("toDO.txt")
////    println("Добро пожаловать в To-Do приложения")
////    while (true){
////        println("Введите задачу (или 0 для выхода)")
////        val userInput = readln()
////        if (userInput == "0"){
////            break
////        }else{
////            file.appendText("$userInput\n")
////            println("Задача сохранена!")
////        }
////    }
////
////    println("\n Ваш список задач")
////    println(file.readText())
//
//    val file = File("toDO2.txt")
//    val n = 1
//    while (true){
//        println("\n ===Меню задач===")
//        println("1 - Добавить задачу")
//        println("2 - Показать все задачи")
//        println("3 - Удалить задачу")
//        println("0 - Выход")
//        println("Выберите действия ")
//    }
//    when (readln()){
//        "1" -> {
//            println("Введите новую задачу")
//            val task = readln()
//            file.appendText("\n$task\n")
//            println("Задача добавлена")
//        }
//        "2" -> {
//            println("Все задачи")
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
//                println("Список задач пуст")
//            } else {
//                println("Задачи для удаления ")
//                tasks.forEachIndexed {  index, task ->
//                    println("${index + 1} $task")
//                }
//                println("Введите номер задачи для удаления")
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
//}