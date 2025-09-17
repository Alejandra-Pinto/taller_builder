package co.unicauca.builder;

public class ResearchProjectBuilder extends ProjectBuilder {
    @Override
    public void setModality() {
        project.setModality("Investigación");
    }

    @Override
    public void addStudent(String student) {
        if(project.getStudent1() == null) {
            project.setStudent1(student);
        } else if(project.getStudent2() == null) {
            project.setStudent2(student);
        } else {
            throw new IllegalStateException("La modalidad Investigación solo permite máximo 2 estudiantes");
        }
    }
}
