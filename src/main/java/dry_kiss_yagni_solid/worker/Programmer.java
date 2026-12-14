package dry_kiss_yagni_solid.worker;

public class Programmer implements Workable {
    @Override
    public void work() {
        System.out.println("Программист пишет код");
    }
}
