package TestComplexTasks.Task3;

import complex_tasks.Task3.GradeService;
import org.junit.jupiter.api.BeforeEach;

public class Precondition {
    protected GradeService<Double> targetClass;

    @BeforeEach
    public void getPrecontidions() {
        this.targetClass = new GradeService<>();
    }
}
