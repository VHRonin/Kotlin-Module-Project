import java.util.Scanner

fun createNote(){
    val scanner = Scanner(System.`in`)
    while (true){
        println("Введите имя заметки")
        println("0. Выход")
        val name = scanner.nextLine()

        var content = ""

        if (name.isBlank()) {
            println("Введена пустая строка. Попробуйте ещё раз")
            continue
        }

        if (name.compareTo("0") == 0) return

        while (true){
            println("Введите содержимое заметки")
            println("0. Выход")

            content = scanner.nextLine()

            if (content.compareTo("0") == 0) return

            if (content.isBlank()) {
                println("Введена пустая строка. Попробуйте ещё раз")
                continue
            }

            break
        }

        val note = Note(
            name = name,
            onSelect = {viewNote(content)},
            content = content
        )

        if (ElementsContainer.selectedArchive == null) {
            print("Непредвиденная ошибка")
            return
        }

        ElementsContainer.selectedArchive?.notes?.add(note)

        println("Заметка ${name} добавлена успешно в архив")
        return
    }
}