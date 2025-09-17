package co.unicauca.builder;

public class ClienteMain {
    public static void main(String[] args) {
        ProjectDirector director = new ProjectDirector();

        // ===== Proyecto de Investigación =====
        ProjectBuilder researchBuilder = new ResearchProjectBuilder();
        director.setBuilder(researchBuilder);
        director.buildProject(
            "Sistema de IA aplicada a educación",
            new String[]{"Ana Torres", "Carlos Pérez"},
            "2025-09-16",
            "Dr. Ramírez",
            new String[]{"MSc. Gómez"},
            "Investigar el impacto de la IA en el aprendizaje.",
            new String[]{"Analizar modelos de IA.", "Probar herramientas en aula.", "Medir impacto académico."}
        );
        Project research = director.getProject();
        research.showInfo();

        // ===== Proyecto de Práctica Profesional =====
        ProjectBuilder profBuilder = new ProfessionProjectBuilder();
        director.setBuilder(profBuilder);
        director.buildProject(
            "Optimización de procesos en empresa X",
            new String[]{"María López"}, // solo 1 estudiante permitido
            "2025-09-16",
            "Ing. Herrera",
            null, // sin codirectores
            "Aplicar conocimientos en el sector productivo.",
            new String[]{"Analizar procesos.", "Implementar mejoras.", "Capacitar personal."}
        );
        Project profession = director.getProject();
        profession.showInfo();

        // ===== Proyecto Plan Coterminal =====
        ProjectBuilder cotBuilder = new CoterminalPlanProjectBuilder();
        director.setBuilder(cotBuilder);
        director.buildProject(
            "Plan Coterminal en Ingeniería de Software",
            new String[]{"Jorge Martínez"}, // solo 1 estudiante permitido
            "2025-09-16",
            "Dr. Suárez",
            null, // sin codirectores
            "Integrar pregrado con posgrado en investigación aplicada.",
            new String[]{"Diseñar plan de estudios.", "Definir líneas de investigación.", "Proponer convenios."}
        );
        Project coterminal = director.getProject();
        coterminal.showInfo();
    }
}
