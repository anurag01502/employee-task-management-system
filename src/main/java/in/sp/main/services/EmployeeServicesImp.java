package in.sp.main.services;

//import java.util.Iterator;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import in.sp.main.entities.EmployeeDTO;
import in.sp.main.entities.TasksDTO;
//import in.sp.main.entities.Tasks;
import in.sp.main.repository.EmployeeRepository;
import in.sp.main.repository.TasksRepository;


@Service
public class EmployeeServicesImp implements EmployeeServices {

	
	@Autowired
	EmployeeRepository employeeRepository;
	
	
	@Autowired
	TasksRepository tasksRepository;
	
	@Override
	public EmployeeDTO insertEmployeeTasks(EmployeeDTO employee) {

	
		for (TasksDTO task : employee.getTaskList()) {
		    task.setEmployee(employee);
		}

		
		employeeRepository.save(employee);		
		
		tasksRepository.saveAll(employee.getTaskList());
		
		return employee;
	}


	@Override
	public List<EmployeeDTO> getAllEmployeesAndTasks() {
		
		
		
		
		return employeeRepository.findAll();
	}


	@Override
	public void deleteATask(long id) {
		
		
		Optional<TasksDTO> taskOptional = tasksRepository.findById(id);
		
		
		
		
		
		if(taskOptional!=null || !taskOptional.isEmpty())
		{
			
			tasksRepository.deleteById(id);;
		}
		
	}


	@Override
	public List<TasksDTO> updateTasksForEmployee( EmployeeDTO employee) {
			
		
		employeeRepository.save(employee);
		tasksRepository.saveAll(employee.getTaskList());
		
		
		return employee.getTaskList();
	}


	@Override
	public List<TasksDTO> getAllTasks() {
		
		return tasksRepository.findAll();
	}


	@Override
	public EmployeeDTO getEmployeeById(long id) {

		
		
		Optional<EmployeeDTO> empOptional = employeeRepository.findById(id);
		
		
		return empOptional.get();
	}


	@Override
	public void deleteEmployeeById(long id) {
		
		
		
		employeeRepository.deleteById(id);
		
	}
	
	

}
