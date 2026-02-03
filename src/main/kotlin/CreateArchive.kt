import java.util.Scanner

fun createArchive(){
    val scanner = Scanner(System.`in`)
    while (true){
        println("Введите имя архива")
        println("0. Выход")

        val name = scanner.nextLine()

        if (name.compareTo("0") == 0) return

        if (name.isBlank()) {
            println("Введена пустая строка. Попробуйте ещё раз")
            continue
        }

        val archive = Archive(
            name = name,
            notes = mutableListOf()
            )

        archive.onSelect = {notesMenu(archive)}

        ElementsContainer.archives.add(archive)

        println("Архив успешно создан")
        return
    }
}