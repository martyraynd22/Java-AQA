package andrei_task.TaskOOP.Task12;

import java.util.ArrayList;
import java.util.List;

public class Libary {
    private String name;
    private List<Book> libaryBook;

    public Libary(String name){
        this.name = name;
        libaryBook = new ArrayList<>();
    }

    public void addBook(Book book, int copy){
        if (findBook(book.getName(), book.getAuthor()) == null){
            book.setAvailableCopies(copy);
            libaryBook.add(book);
        }
        else {
            findBook(book.getName(), book.getAuthor()).setAvailableCopies(book.getCopy() + copy);
        }
    }

    private Book findBook(String name, String author) {
        for (Book b : libaryBook) {
            if (b.getName().equals(name) && b.getAuthor().equals(author)) {
                return b;
            }
        }
        return null;
    }

    public void sendBook(Book book){
        if(findBook(book.getName(), book.getAuthor())!= null) {
            if (book.getStatus() == BookStatus.DOSTYPNO) {
                book.setCopy(book.getCopy() - 1);
            }
            if (book.getStatus() == BookStatus.NE_DOSTYPNO) {
                System.out.println("Нет доступных книг для выдачи");
            }
        }
    }

    public void vozvratBook(Book book){
        if (findBook(book.getName(), book.getAuthor())!=null){
            book.setCopy(book.getCopy() + 1);
        }
    }

    public void allBooks(){
        List<Book> l1 = new ArrayList<>();
        for (Book b : libaryBook){
            if (b.getStatus() == BookStatus.DOSTYPNO){
                l1.add(b);
            }
        }
        for (Book b : l1){
            System.out.println(b.getName() + " " +  b.getAuthor() + " " + b.getCopy());
        }
    }
}
