 package in.sp.main.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import in.sp.main.entities.TasksDTO;

public interface TasksRepository extends JpaRepository<TasksDTO, Long> {

}
