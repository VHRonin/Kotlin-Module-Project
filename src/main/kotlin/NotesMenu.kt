fun notesMenu(archive: Archive){
    ElementsContainer.selectedArchive = archive

    val menuHandler = MenuHandler()

    menuHandler.printMenu(archive.notes, "notes")
}