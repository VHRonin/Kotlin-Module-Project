import java.util.Scanner

fun viewNote(content: String){
    val scanner = Scanner(System.`in`)

    while (true){
        println("Вывод содержимого заметки:")
        println(content)
        println("0. Выход")

        val input = scanner.nextLine().toIntOrNull()

        when (input){
            null -> {
                println("Некорректный ввод. Введите номер нужного вам элемента")
                continue
            }
            0 -> return
            else -> println("Неверная команда")
        }
    }
}