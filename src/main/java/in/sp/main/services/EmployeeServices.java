package in.sp.main.services;


import java.util.List;

import org.apache.coyote.http11.filters.VoidInputFilter;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import in.sp.main.entities.EmployeeDTO;
import in.sp.main.entities.TasksDTO;

@Service
public interface EmployeeServices {

	
	@Transactional
	public EmployeeDTO insertEmployeeTasks(EmployeeDTO employee);
	
	
	@Transactional
	public List<EmployeeDTO> getAllEmployeesAndTasks();
	
	
	@Transactional
	public void deleteATask(long id);
	
	
	@Transactional 
	public List<TasksDTO> updateTasksForEmployee(EmployeeDTO employee);
	
	
	@Transactional
	
	public List<TasksDTO> getAllTasks();
	
	
	@Transactional
	
	public EmployeeDTO getEmployeeById(long id);
	
	
	@Transactional
	
	public void deleteEmployeeById(long id);
}
