package andrei_task.TaskOOP.Task12;

public class Main {
    public static void main(String[] args) {
        Book b1 = new Book("Война и Мир","Толстой");
        Book b3 = new Book("Мертвые души","Гоголь");
        Book b4 = new Book("Айболит","Чуковский");

        Libary libary = new Libary("Библиотека");
        libary.addBook(b1,2);
        libary.addBook(b1,3);
        libary.addBook(b3,2);
        libary.addBook(b4,2);
        libary.allBooks();
        libary.sendBook(b1);
        libary.allBooks();
        libary.vozvratBook(b1);
        libary.allBooks();
    }
}
