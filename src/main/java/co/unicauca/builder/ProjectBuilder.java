package co.unicauca.builder;

import java.util.List;

public abstract class ProjectBuilder {
    protected Project project;

    public void createNewProject() {
        project = new Project();
    }

    public Project getProject() {
        return project;
    }

    // Métodos comunes con validaciones
    public void setTitle(String title) {
        project.setTitle(title);
    }

    public void setCreationDate(String date) {
        project.setCreationDate(date);
    }

    public void setDirector(String director) {
        if(director == null || director.isEmpty()) {
            throw new IllegalArgumentException("El director es obligatorio");
        }
        project.setDirector(director);
    }

    public void addCoDirector(String coDirector) {
        if(project.getCoDirector1() == null) {
            project.setCoDirector1(coDirector);
        } else if(project.getCoDirector2() == null) {
            project.setCoDirector2(coDirector);
        } else {
            throw new IllegalStateException("Un proyecto no puede tener más de 2 codirectores");
        }
    }

    public void setGeneralObjective(String generalObjective) {
        project.setGeneralObjective(generalObjective);
    }

    public void addSpecificObjective(String objective) {
        List<String> objs = project.getSpecificObjectives();
        if(objs.size() >= 4) {
            throw new IllegalStateException("Un proyecto no puede tener más de 4 objetivos específicos");
        }
        objs.add(objective);
    }

    // Métodos abstractos que cada modalidad implementa con su lógica
    public abstract void addStudent(String student);
    public abstract void setModality();
}
