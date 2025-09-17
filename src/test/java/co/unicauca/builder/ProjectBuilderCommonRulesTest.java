package co.unicauca.builder;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ProjectBuilderCommonRulesTest {
    private ProjectDirector director;
    private ResearchProjectBuilder builder; // usamos research para las pruebas comunes

    @BeforeEach
    void setUp() {
        director = new ProjectDirector();
        builder = new ResearchProjectBuilder();
        director.setBuilder(builder);
    }

    @Test
    void testDirectorIsMandatory() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            builder.setDirector(null);
        });
        assertEquals("El director es obligatorio", exception.getMessage());
    }

    @Test
    void testMaxFourSpecificObjectives() {
        builder.setGeneralObjective("General");
        builder.addSpecificObjective("Obj1");
        builder.addSpecificObjective("Obj2");
        builder.addSpecificObjective("Obj3");
        builder.addSpecificObjective("Obj4");

        Exception exception = assertThrows(IllegalStateException.class, () -> {
            builder.addSpecificObjective("Obj5");
        });
        assertEquals("Un proyecto no puede tener más de 4 objetivos específicos", exception.getMessage());
    }
}
