package co.unicauca.builder;

public class CoterminalPlanProjectBuilder extends ProjectBuilder {
    @Override
    public void setModality() {
        project.setModality("Plan Coterminal");
    }

    @Override
    public void addStudent(String student) {
        if(project.getStudent1() == null) {
            project.setStudent1(student);
        } else {
            throw new IllegalStateException("Plan Coterminal solo permite 1 estudiante");
        }
    }
}
