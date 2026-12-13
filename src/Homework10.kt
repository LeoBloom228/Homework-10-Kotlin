// Что может делать читатель
interface BookLending {
    fun borrowBook(title: String)
    fun returnBook(title: String)
}

// Что может делать администратор
interface CatalogEditing {
    fun addBook(title: String)
}


class LibraryCatalog : BookLending, CatalogEditing {
    private val available = mutableListOf<String>()
    private val borrowed = mutableListOf<String>()

    override fun addBook(title: String) {
        available.add(title)
        println("В каталог добавлена книга: «$title»")
    }

    override fun borrowBook(title: String) {
        if (available.remove(title)) {
            borrowed.add(title)
            println("Книга «$title» выдана")
        } else {
            println("Книги «$title» нет в наличии")
        }
    }

    override fun returnBook(title: String) {
        if (borrowed.remove(title)) {
            available.add(title)
            println("Книга «$title» возвращена")
        } else {
            println("Книга «$title» не числится выданной")
        }
    }

    fun printCatalog() {
        println("В наличии: $available")
    }
}


class Reader(val name: String, lending: BookLending) : BookLending by lending

class Admin(val name: String, editing: CatalogEditing) : CatalogEditing by editing

fun main() {
    val catalog = LibraryCatalog()

    val admin = Admin("Анна", catalog)
    val reader = Reader("Олег", catalog)

    println("--- Администратор ---")
    admin.addBook("Kotlin в действии")
    admin.addBook("Чистый код")
    catalog.printCatalog()

    println("--- Читатель ---")
    reader.borrowBook("Чистый код")
    reader.borrowBook("Чистый код")     // already borrowed
    reader.borrowBook("Война и мир")    // not in the catalog
    catalog.printCatalog()

    reader.returnBook("Чистый код")
    catalog.printCatalog()
}