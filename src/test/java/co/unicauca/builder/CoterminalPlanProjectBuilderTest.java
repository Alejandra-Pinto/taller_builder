package co.unicauca.builder;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CoterminalPlanProjectBuilderTest {
    private ProjectDirector director;
    private CoterminalPlanProjectBuilder builder;

    @BeforeEach
    void setUp() {
        director = new ProjectDirector();
        builder = new CoterminalPlanProjectBuilder();
        director.setBuilder(builder);
    }

    @Test
    void testOnlyOneStudentAllowed() {
        builder.addStudent("Jorge Martínez");
        Project project = director.getProject();
        assertEquals("Jorge Martínez", project.getStudent1());
    }

    @Test
    void testFailsWithTwoStudents() {
        builder.addStudent("Jorge");
        Exception exception = assertThrows(IllegalStateException.class, () -> {
            builder.addStudent("Pedro");
        });
        assertEquals("Plan Coterminal solo permite 1 estudiante", exception.getMessage());
    }
}
