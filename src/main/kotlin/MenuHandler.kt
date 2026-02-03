import java.util.Scanner

class MenuHandler {
    val scanner = Scanner(System.`in`)

    private fun isArchive(menuName: String): Boolean = if (menuName.compareTo("archive") == 0) true else false

    private fun printElements(elements: MutableList<MenuElement>, menuName: String){
        println("Список ${if (isArchive(menuName)) "архивов" else "заметок"}:")
        println("0. Создать ${if (isArchive(menuName)) "архив" else "заметку"}")
        elements.forEachIndexed { index, element -> println("${index + 1}. ${element.name}") }
        println("${elements.size + 1}. Выход")
    }

    fun printMenu(elements: MutableList<MenuElement>, menuName: String){
        while (true){
            printElements(elements, menuName)

            println("Введите номер нужного вам элемента")
            val input: Int? = scanner.nextLine().toIntOrNull()

            if (input == null) {
                println("Некорректный ввод. Введите номер нужного вам элемента")
                continue
            }

            when (input){
                0 -> {
                    if (isArchive(menuName)) createArchive()
                    else createNote()
                }
                in 1..elements.size -> elements[input - 1].onSelect()
                elements.size + 1 -> {
                    if (isArchive(menuName)) println("Выходим из программы...")
                    return
                }
                else -> {
                    println("Неверный номер. Попробуйте ещё раз")
                }
            }
        }
    }
}