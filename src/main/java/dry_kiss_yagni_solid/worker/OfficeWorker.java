package dry_kiss_yagni_solid.worker;

public class OfficeWorker implements Workable, Eatable {
    @Override
    public void work() {
        System.out.println("Офисный работник работает");
    }

    @Override
    public void eat() {
        System.out.println("Офисный работник обедает");
    }
}