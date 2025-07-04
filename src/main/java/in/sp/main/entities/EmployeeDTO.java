package in.sp.main.entities;

import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table
public class EmployeeDTO {

	
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private long e_id;
	
	@Column
	private String employee_name;
	
	
	@Column
	private float employee_experience;
	
	
	@Column
	private String employee_role;
	
	
	
	@OneToMany(cascade = CascadeType.ALL,orphanRemoval = true,mappedBy = "employee",fetch = FetchType.EAGER)
	@JsonManagedReference
	private List<TasksDTO> taskList;

	public String getEmployee_name() {
		return employee_name;
	}

	public void setEmployee_name(String employee_name) {
		this.employee_name = employee_name;
	}

	public float getEmployee_experience() {
		return employee_experience;
	}

	public void setEmployee_experience(float employee_experience) {
		this.employee_experience = employee_experience;
	}

	public String getEmployee_role() {
		return employee_role;
	}

	public void setEmployee_role(String employee_role) {
		this.employee_role = employee_role;
	}

	public long getE_id() {
		return e_id;
	}

	public void setE_id(long e_id) {
		this.e_id = e_id;
	}

	public List<TasksDTO> getTaskList() {
		return taskList;
	}

	public void setTaskList(List<TasksDTO> taskList) {
		this.taskList = taskList;
	}

	
	
	
	
}
