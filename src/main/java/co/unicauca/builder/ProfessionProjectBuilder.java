package co.unicauca.builder;

public class ProfessionProjectBuilder extends ProjectBuilder {
    @Override
    public void setModality() {
        project.setModality("Práctica profesional");
    }

    @Override
    public void addStudent(String student) {
        if(project.getStudent1() == null) {
            project.setStudent1(student);
        } else {
            throw new IllegalStateException("Práctica profesional solo permite 1 estudiante");
        }
    }
}
