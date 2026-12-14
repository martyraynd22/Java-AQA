package complex_tasks.Task6;

import java.time.LocalDate;
import java.util.Objects;

public class Task <T> {
    private final T id;
    private Priority priority;
    private final LocalDate date;
    boolean isClosed;

    public Task(T id, Priority priority, LocalDate date) {
        this.id = id;
        this.priority = priority;
        this.date = date;
    }


    public T getId() {
        return id;
    }

    public Priority getPriority() {
        return priority;
    }


    public LocalDate getDate() {
        return date;
    }


    @Override
    public String toString() {
        return "Task{" +
                "id=" + id +
                ", priority=" + priority +
                ", date=" + date +
                '}';
    }

    public boolean isClosed() {
        return isClosed;
    }

    public void closeTask() {
        this.isClosed = true;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Task<?> task = (Task<?>) o;
        return isClosed == task.isClosed && Objects.equals(id, task.id) && priority == task.priority &&  Objects.equals(date, task.date);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, priority, date, isClosed);
    }
}
