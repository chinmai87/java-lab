// Abstract class
abstract class LibraryItem {
    String title;

    LibraryItem(String title) {
        this.title = title;
    }

    // Abstract methods
    abstract void issue();
    abstract void returnItem();
}

// Book class
class Book1 extends LibraryItem {

    Book1(String title) {
        super(title);
    }

    void issue() {
        System.out.println("Book1 \"" + title + "\" has been issued.");
    }

    void returnItem() {
        System.out.println("Book1 \"" + title + "\" has been returned.");
    }
}

// Magazine class
class Magazine extends LibraryItem {

    Magazine(String title) {
        super(title);
    }

    void issue() {
        System.out.println("Magazine \"" + title + "\" has been issued.");
    }

    void returnItem() {
        System.out.println("Magazine \"" + title + "\" has been returned.");
    }
}

// Main class
public class LibraryDemo {
    public static void main(String[] args) {

        Book1 b = new Book1("Java Programming");
        Magazine m = new Magazine("Tech World");

        b.issue();
        b.returnItem();

        System.out.println();

        m.issue();
        m.returnItem();
    }
}