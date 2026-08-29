package in.ty.entity;

import java.util.List;


import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;


@Entity
public class Course {
	@Id
	private int courseId;
	private String courseName;
	private int duration;
	@ManyToOne
private Department dept;
	
	
	List<Student> student;
	public List<Student> getStudent() {
		return student;
	}
	public void setStudent(List<Student> student) {
		this.student = student;
	}
	
	public Department getDept() {
		return dept;
	}
	public void setDept(Department dept) {
		this.dept = dept;
	}
	public int getCourseId() {
		return courseId;
	}
	public void setCourseId(int courseId) {
		this.courseId = courseId;
	}
	public String getCourseName() {
		return courseName;
	}
	public void setCourseName(String courseName) {
		this.courseName = courseName;
	}
	public int getDuration() {
		return duration;
	}
	public void setDuration(int duration) {
		this.duration = duration;
	}
	
	
//	public Course(int courseId, String courseName, int duration) {
//		super();
//		this.courseId = courseId;
//		this.courseName = courseName;
//		this.duration = duration;
//		this.dept=dept;
//		this.student=student;
//		
//	}
	public Course() {
		super();
		this.courseId=courseId;
		this.courseName=courseName;
		this.duration=duration;
		this.dept=dept;
		this.student=student;
	}
	

}
