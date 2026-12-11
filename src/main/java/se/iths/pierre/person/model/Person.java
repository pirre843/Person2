package se.iths.pierre.person.model;

import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity

public class Person {                  //mappedBy hänvisar attribut till pers.
    @OneToMany(mappedBy = "person")//en person kan ha många uppgifter.
    private List<Task> tasks = new ArrayList<>();


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "person_id")
    private Integer id;


    private
    @Column(name = "first_name", nullable = false, length = 30)
    String firstName;
    private
    @Column(name = "last_name", nullable = false, length = 30)
    String lastName;
    private
    @Column(name = "dob")
    LocalDate dob;
    private
    @Column(name = "income")
    Double income; // column kopplar attributet till
    //databaskolumn


    @Override
    public String toString() {
        return "Person{" +
                "id=" + id +
                ", firstName='" + firstName + '\'' +
                ", lastName='" + lastName + '\'' +
                ", dob=" + dob +
                ", income=" + income +
                '}';
    }

    public Double getIncome() {
        return income;
    }

    public void setIncome(Double income) {
        this.income = income;
    }

    public LocalDate getDob() {
        return dob;
    }

    public void setDob(LocalDate dob) {
        this.dob = dob;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public Integer getId() {
        return id;
    }
//public Person(String title) {
    //this.title = title;


    public Person() {
    }


    public Person(String firstName, String lastName
            , LocalDate dob, Double income) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.dob = dob;
        this.income = income;
//konstruktor
    }

    public void addTask(Task task) {
        addTask(task);
        task.setPerson(this);
    }

    public List<Task> getTasks() {
        return tasks;
    }

    public void setTasks(List<Task> tasks) {
        this.tasks = tasks;
    }

    public void setId(Integer id) {
        this.id = id;
    }

}