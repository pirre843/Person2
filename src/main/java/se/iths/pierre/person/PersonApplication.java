package se.iths.pierre.person;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import se.iths.pierre.person.model.Person;
import se.iths.pierre.person.model.Task;
import se.iths.pierre.person.repository.PersonRepository;
import se.iths.pierre.person.repository.TaskRepository;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;

///
@SpringBootApplication
public class PersonApplication implements CommandLineRunner {


    private final PersonRepository personRepository;     //private attribut är privat
    //final kan inte tilldelas igen
    private final TaskRepository taskRepository;


    @Autowired
    public PersonApplication(PersonRepository personRepository,
                             TaskRepository taskRepository) {
        this.personRepository = personRepository;
        this.taskRepository = taskRepository;

        //Dependency injection  PersonRepository interfacet hanterar databasoperationer
        //personRepository objekt Springboot skickar in genom konstruktorn
        //this.personReposiTory klassens attribut
        //Dependency injection  TaskRepository interfacet hanterar databasoperationer
    }    //Dependency injection  TaskRepository objekt Springboot skickar in genom konstruktorn

    public static void main(String[] args) {
        SpringApplication.run(PersonApplication.class, args);
    }


    @Override
    public void run(String... args) throws Exception {

        Person existingperson = personRepository.findById(2).orElseThrow();
        Task task = new Task("Answer email", existingperson);
        Task task1 = new Task("Project", existingperson);
        taskRepository.save(task);
        taskRepository.save(task1);
        IO.println("Task saved");

        boolean running = true;

        while (running) {
            IO.println("1, Create new person");
            IO.println("2, Show all persons i  database");
            IO.println("0, Quit");

            String choice = IO.readln("Meny");
            switch (choice) {

                case "1" -> { //MySQL sparar automatiskt med id
                    String firstName = IO.readln("Firstname: ");
                    String lastName = IO.readln("lastname: ");
                    LocalDate dob; // = LocalDate.parse(IO.readln("ÅÅÅÅ-MM-DD: "));
                    while (true) {
                        try {
                            dob = LocalDate.parse(IO.readln("ÅÅÅÅ-MM-DD: "));
                            break;
                        } catch (DateTimeParseException e) {
                            IO.println("Try again");
                        }
                    }
                    double income;
                    while (true) {
                        try {
                            Double income1 = Double.parseDouble(IO.readln("Income: ").trim());
                            income = income1;
                            break;
                        } catch (NumberFormatException e) {
                            IO.println("Income must be a number");
                        }
                    }
                    //double income = Double.parseDouble((IO.readln("Income")));
                    Person person = new Person(firstName, lastName, dob, income);
                    personRepository.save(person);
                    IO.println("person saved");


                }
                case "2" -> {

                    for (Person p : personRepository.findAll()) {
                        IO.println(p.getId() + " " +
                                p.getFirstName() + " " +
                                p.getLastName() + " " +
                                p.getDob() + " " +
                                p.getIncome());


                    }
                }
                case "0" -> {
                    running = false;
                    IO.println("Applikation closed");
                }
                default -> IO.println("Try again");


                //System.exit(0);

            }

        }

        Person person = new Person("Sara", "Pettersson", LocalDate.of(1990, 11, 12),

                340000.0);

        // personRepository.save(person);

        Person person1 = new Person("Pelle", "Johansson", LocalDate.of(1986, 5, 6),
                44000.0);

        //personRepository.save(person1);

        Person person2 = new Person("Christian", "Andersson", LocalDate.of(1999, 5, 16),
                38000.0);

        //personRepository.save(person2);

        Person person3 = new Person("Erika", "Andersson", LocalDate.of(1989, 8, 11),
                51000.0);

        //personRepository.save(person3);

        Person person4 = new Person("Lars", "Larsson", LocalDate.of(1982, 11, 9),
                34100.0);

        //personRepository.save(person4);


   /*     Optional<Person> foundPerson = personRepository.findById(person4.getId());
//skriver ut person4 med id4 som är inlagd och sparad
        if (foundPerson.isPresent()) {

            IO.println(foundPerson.get().getFirstName());
        } else {
            IO.println("Personen finns inte");
        }*/
//            for (Person p : personRepository.findAll()) { //hämtar  alla i tabellen
//                IO.println(p.getId() + " " +
//                        p.getFirstName() + " " +
//                        p.getLastName() + " " +
//                        p.getDob() + " " +
//                        p.getIncome());
////for person p : loopar genom person object
//            }


    }
}





