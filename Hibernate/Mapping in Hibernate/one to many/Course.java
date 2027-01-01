package onedirection;

import java.util.HashSet;
import java.util.Set;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;


@Entity
public class Course {
	
	@Id
	private int cid;
	private String cname;
	private float duration;
	
	@OneToMany(cascade = CascadeType.ALL,orphanRemoval = true)
	private Set<Student> st = new HashSet<>();
	
	public int getCid() {
		return cid;
	}
	public void setCid(int cid) {
		this.cid = cid;
	}
	public String getCname() {
		return cname;
	}
	public void setCname(String cname) {
		this.cname = cname;
	}
	public float getDuration() {
		return duration;
	}
	public void setDuration(float duration) {
		this.duration = duration;
	}
	public Set<Student> getSt() {
		return st;
	}
	public void setSt(Set<Student> st) {
		this.st = st;
	}
	
	

}
