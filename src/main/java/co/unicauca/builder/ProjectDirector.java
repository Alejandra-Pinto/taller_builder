package co.unicauca.builder;

public class ProjectDirector {
    private ProjectBuilder builder;

    public void setBuilder(ProjectBuilder builder) {
        this.builder = builder;
        this.builder.createNewProject(); // cada vez que se cambia builder, inicia un proyecto nuevo
        this.builder.setModality();      // fija la modalidad según el builder
    }

    public Project getProject() {
        return builder.getProject();
    }

    public void buildProject(String title, String[] students, String creationDate, String directorName, String[] coDirectors, String generalObj, String[] specificObjs) {

        builder.setTitle(title);

        if (students != null) {
            for (String s : students) {
                builder.addStudent(s);
            }
        }

        builder.setCreationDate(creationDate);
        builder.setDirector(directorName);

        if (coDirectors != null) {
            for (String c : coDirectors) {
                builder.addCoDirector(c);
            }
        }

        builder.setGeneralObjective(generalObj);

        if (specificObjs != null) {
            for (String obj : specificObjs) {
                builder.addSpecificObjective(obj);
            }
        }
    }
}
