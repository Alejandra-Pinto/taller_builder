package co.unicauca.builder;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ProfessionProjectBuilderTest {
    private ProjectDirector director;
    private ProfessionProjectBuilder builder;

    @BeforeEach
    void setUp() {
        director = new ProjectDirector();
        builder = new ProfessionProjectBuilder();
        director.setBuilder(builder);
    }

    @Test
    void testOnlyOneStudentAllowed() {
        builder.addStudent("María López");
        Project project = director.getProject();
        assertEquals("María López", project.getStudent1());
    }

    @Test
    void testFailsWithTwoStudents() {
        builder.addStudent("María López");
        Exception exception = assertThrows(IllegalStateException.class, () -> {
            builder.addStudent("Otro Estudiante");
        });
        assertEquals("Práctica profesional solo permite 1 estudiante", exception.getMessage());
    }
}
