package se.iths.pierre.person.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import se.iths.pierre.person.model.Person;

public interface PersonRepository extends JpaRepository<Person, Integer> {

    
}
