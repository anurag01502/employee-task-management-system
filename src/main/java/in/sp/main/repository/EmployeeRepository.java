package in.sp.main.repository;



import org.springframework.data.jpa.repository.JpaRepository;

import in.sp.main.entities.EmployeeDTO;

public interface EmployeeRepository extends JpaRepository<EmployeeDTO, Long> {

}
