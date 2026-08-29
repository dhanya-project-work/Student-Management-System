package in.mecw.two;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

import in.ty.dao.CourseDao;
import in.ty.dao.DepartmentDao;
import in.ty.dao.StudentDao;
import in.ty.dao.TeacherDao;
import in.ty.entity.Course;
import in.ty.entity.Department;
import in.ty.entity.Student;
import in.ty.entity.Teacher;

public class ApplicationDriver {
	public static void main(String[] args) {
		EntityManagerFactory emf=Persistence.createEntityManagerFactory("dev");
//		DepartmentDao deptDao=new DepartmentDao(emf);
//		Department d=new Department();
//		d.setDepartmentId(1);
//		d.setDepartmentName("CSE");
//		d.setLocation("Salem");
//		List<Course> course =new ArrayList<Course>();
//		Course c1=new Course(1,"DataScience",4);
//		Course c2=new Course(2,"AIML",4);
//		Course c3=new Course(3,"Cyber",4);
//		course.add(c1);
//		course.add(c2);
//		course.add(c3);
//		d.setCourse(course);
//		deptDao.addDepartment(d);
		
//		StudentDao StudentDao=new StudentDao(emf);
//		Student s=new Student();
//		s.setAge(20);
//		s.setName("dev");
//		s.setEmail("dhadkd@gmail.com");
//		s.setPhone(45678);
//		s.setStudentId(33);
//		StudentDao.addStudent(s);
		
		
//		TeacherDao TeacherDao=new TeacherDao(emf);
//		Teacher t=new Teacher();
//		t.setEmail("dhan4@gmail.com");
//		t.setName("dev");
//		t.setSpecialization("Java");
//		t.setTeacherId(102);
//		TeacherDao.addTeacher(t);
//		
		
		CourseDao CourseDao=new CourseDao(emf);
		Course crs=new Course();
		crs.setCourseId(2);
		crs.setCourseName("dev");
		crs.setDuration(3);
		CourseDao.addCourse(crs);	
	}

}
