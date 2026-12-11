package se.iths.pierre.person.model;

import jakarta.persistence.*;

@Entity //  mappning av data till tabellen i databasen
@Table(name = "tasks") //tabellens namn i databasen

public class Task {
    @Id     //Primärnyckel
    @GeneratedValue(strategy = GenerationType.IDENTITY)//Genererar  id automatiskt

    private Integer id;
    private String title;

    @ManyToOne(optional = false)
    @JoinColumn(name = "person_id", nullable = false)//skapar främande nyckel.kopplar.
    private Person person;

    public Task(String title, Person person) {
        this.title = title;
        this.person = person;//konstruktor
    }


    public Task() {

    }

    public Person getPerson() {
        return person;
    }

    public String getTitle() {
        return title;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setPerson(Person person) {
        this.person = person;
    }
}

