package andrei_task.TaskOOP.Task12;

public class Book {
    private String name;
    private String author;
    private BookStatus status;
    private int copy;

    public Book(String name, String author) {
        this.name = name;
        this.author = author;
    }

    public String getName() {
        return name;
    }

    public String getAuthor() {
        return author;
    }

    public BookStatus getStatus() {
        return status;
    }

    public void setStatus(BookStatus status) {
        this.status = status;
    }

    public int getCopy() {
        return copy;
    }

    public void setCopy(int copy) {
        this.copy = copy;
    }

    public void setAvailableCopies(int copy) {
        this.copy = copy;
        this.status = copy > 0 ? BookStatus.DOSTYPNO : BookStatus.NE_DOSTYPNO;
    }
}
