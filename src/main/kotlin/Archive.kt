class Archive(override val name: String,  var notes: MutableList<MenuElement>): MenuElement{
    override var onSelect: () -> Unit = {}
}