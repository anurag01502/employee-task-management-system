package in.sp.main.entities;

import com.fasterxml.jackson.annotation.JsonBackReference;

//import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table
public class TasksDTO {

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)	
	private long t_id;
	
	
	@Column
	private String task_name;
	
	
	@Column
	private float task_duration_in_weeks;
	
	
	@Column
	private String task_priority;
	
	
	@ManyToOne(fetch = FetchType.EAGER )
	@JoinColumn(name = "emp_id",referencedColumnName = "e_id" )
	@JsonBackReference
	private EmployeeDTO employee;

	public String getTask_name() {
		return task_name;
	}

	public void setTask_name(String task_name) {
		this.task_name = task_name;
	}

	public float getTask_duration_in_weeks() {
		return task_duration_in_weeks;
	}

	public void setTask_duration_in_weeks(float task_duration_in_weeks) {
		this.task_duration_in_weeks = task_duration_in_weeks;
	}

	public String getTask_priority() {
		return task_priority;
	}

	public void setTask_priority(String task_priority) {
		this.task_priority = task_priority;
	}

	public long getT_id() {
		return t_id;
	}

	public void setT_id(long t_id) {
		this.t_id = t_id;
	}

	public EmployeeDTO getEmployee() {
		return employee;
	}

	public void setEmployee(EmployeeDTO employee) {
		this.employee = employee;
	}
	
	
	
}
