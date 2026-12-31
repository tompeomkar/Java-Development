package Developer;

import org.hibernate.annotations.DynamicUpdate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@DynamicUpdate
@Table(name="Developer")
public class Data implements Requirement{
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="developer_id")
	int id;
	
	@Column(name="developer_name")
	public String name;
	
	@Column(name="developer_experience")
	public String experience;
	
	@Column(name="developer_salary")
	public Float salary;
	
	@Column(name="developer_company")
	public String company;
	
	@Column(name="developer_designation")
	public String designation;
	
	public Data()
	{
		
	}
	
	public Data(String na, String ex, Float sa, String c, String de)
	{
		name = na;
		experience = ex;
		salary = sa;
		company = c;
		designation = de;
		
	}
	
	
}
