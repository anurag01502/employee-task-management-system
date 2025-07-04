package in.sp.main.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import in.sp.main.entities.EmployeeDTO;
import in.sp.main.entities.TasksDTO;
import in.sp.main.repository.TasksRepository;
import in.sp.main.services.EmployeeServicesImp;

//import in.sp.main.services.EmployeeServicesImp;

@RestController
public class EmployeeTasksController {

	
	@Autowired
      TasksRepository tasksRepository;

	
	@Autowired
	EmployeeServicesImp employeeServicesImp;


    EmployeeTasksController(TasksRepository tasksRepository) {
        this.tasksRepository = tasksRepository;
    }
	
    
    
    
	
    @GetMapping("/tasks")
	public List<TasksDTO> getAllTasks() 
	{
		
		
		
		return employeeServicesImp.getAllTasks();
	}    
    
    
	@PatchMapping("/employee")
	public ResponseEntity<EmployeeDTO> updateTasksForEmployee(@RequestBody EmployeeDTO employee)
	{
		
		if(employee!=null)
		{
		 employeeServicesImp.updateTasksForEmployee(employee);
		 return ResponseEntity.ok(employee);
		}
		 return ResponseEntity.notFound().build();
		
	}
	

	
	@PostMapping("/employee")
	public EmployeeDTO insertEmployeewithMultipleTasks(@RequestBody EmployeeDTO employee)
	{
		
		
		
		return employeeServicesImp.insertEmployeeTasks(employee);
	}
	
	
	@GetMapping("/employee")
	
	public List<EmployeeDTO> getAllEmployees() 
	{
		
		
		
		return employeeServicesImp.getAllEmployeesAndTasks();
	}
	
	@DeleteMapping("/task/{id}")
	public ResponseEntity<Void> deleteTaskById(@PathVariable long id)
	{
		employeeServicesImp.deleteATask(id);
		
		return ResponseEntity.noContent().build();
	}
	
	@GetMapping("/employee/{id}")	
	public EmployeeDTO getEmployeeByID(@PathVariable long id)
	{
		
		
		return employeeServicesImp.getEmployeeById(id);
	}
	
	@DeleteMapping("/employee/{id}")
	
	public ResponseEntity<Void> deleteEmployeeById(@PathVariable long id)
	{
		
		EmployeeDTO employeeDTO = getEmployeeByID(id);
		
		if(employeeDTO!=null)
		{
			employeeServicesImp.deleteEmployeeById(id);
		}
		
		return ResponseEntity.noContent().build();
	}
	
	
}
