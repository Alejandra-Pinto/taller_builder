package co.unicauca.builder;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ResearchProjectBuilderTest {
    private ProjectDirector director;
    private ResearchProjectBuilder builder;

    @BeforeEach
    void setUp() {
        director = new ProjectDirector();
        builder = new ResearchProjectBuilder();
        director.setBuilder(builder);
    }

    @Test
    void testAllowsTwoStudentsInResearch() {
        builder.addStudent("Ana Torres");
        builder.addStudent("Carlos Pérez");
        Project project = director.getProject();
        assertEquals("Ana Torres", project.getStudent1());
        assertEquals("Carlos Pérez", project.getStudent2());
    }

    @Test
    void testFailsWithThreeStudents() {
        builder.addStudent("Ana");
        builder.addStudent("Carlos");
        Exception exception = assertThrows(IllegalStateException.class, () -> {
            builder.addStudent("María");
        });
        assertEquals("La modalidad Investigación solo permite máximo 2 estudiantes", exception.getMessage());
    }
}
