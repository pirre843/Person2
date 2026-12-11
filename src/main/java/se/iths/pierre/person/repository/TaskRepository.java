package se.iths.pierre.person.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import se.iths.pierre.person.model.Task;

public interface TaskRepository extends JpaRepository<Task, Integer> {
}
