fun archivesMenu(){
    var archives: MutableList<MenuElement> = ElementsContainer.archives

    val menuHandler = MenuHandler()

    menuHandler.printMenu(archives, "archive")
}