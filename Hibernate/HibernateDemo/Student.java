package HibernateDemo;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Table(name="Student_info") //change table name
@Entity
public class Student {
	
	@Id //pk
	@Column(name="stu_rollno") //change col name
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	int rollno;
	
	@Column(name="stu_name")
	String name;
	
	@Column(name="stu_marks")
	float marks;
	
	public Student()
	{
		
	}
	
	public Student(String na,Float ma) {
		name = na;
		marks = ma;
	}

}
