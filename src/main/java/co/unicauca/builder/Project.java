package co.unicauca.builder;

import java.util.ArrayList;
import java.util.List;

public class Project {
    private String title;
    private String modality;
    private String student1;
    private String student2;  // Solo se usa en investigación
    private String creationDate;
    private String director;
    private String coDirector1;
    private String coDirector2;
    private String generalObjective;
    private List<String> specificObjectives;

    // Constructor
    public Project() {
        this.specificObjectives = new ArrayList<>();
    }

    // Getters y Setters
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getModality() { return modality; }
    public void setModality(String modality) { this.modality = modality; }

    public String getStudent1() { return student1; }
    public void setStudent1(String student1) { this.student1 = student1; }

    public String getStudent2() { return student2; }
    public void setStudent2(String student2) { this.student2 = student2; }

    public String getCreationDate() { return creationDate; }
    public void setCreationDate(String creationDate) { this.creationDate = creationDate; }

    public String getDirector() { return director; }
    public void setDirector(String director) { this.director = director; }

    public String getCoDirector1() { return coDirector1; }
    public void setCoDirector1(String coDirector1) { this.coDirector1 = coDirector1; }

    public String getCoDirector2() { return coDirector2; }
    public void setCoDirector2(String coDirector2) { this.coDirector2 = coDirector2; }

    public String getGeneralObjective() { return generalObjective; }
    public void setGeneralObjective(String generalObjective) { this.generalObjective = generalObjective; }

    public List<String> getSpecificObjectives() { return specificObjectives; }
    public void setSpecificObjectives(List<String> specificObjectives) { this.specificObjectives = specificObjectives; }

    // Método para mostrar información del proyecto
    public void showInfo() {
        System.out.println("=== Proyecto de Grado ===");
        System.out.println("Título: " + title);
        System.out.println("Modalidad: " + modality);
        System.out.println("Estudiante 1: " + student1);
        if(student2 != null) System.out.println("Estudiante 2: " + student2);
        System.out.println("Fecha de creación: " + creationDate);
        System.out.println("Director: " + director);
        if(coDirector1 != null) System.out.println("Codirector 1: " + coDirector1);
        if(coDirector2 != null) System.out.println("Codirector 2: " + coDirector2);
        System.out.println("Objetivo general: " + generalObjective);
        if(!specificObjectives.isEmpty()) {
            System.out.println("Objetivos específicos:");
            for(String obj : specificObjectives) {
                System.out.println("- " + obj);
            }
        }
        System.out.println("=========================\n");
    }
}
