package in.ty.dao;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.TypedQuery;

import in.ty.entity.Address;
import in.ty.entity.Course;
import in.ty.entity.Department;
import in.ty.entity.Student;

public class StudentDao {
	
		private EntityManagerFactory emf;
		public StudentDao(EntityManagerFactory emf) {
			this.emf=emf;
		}
		public String addStudent(Student std) {
			EntityManager em=emf.createEntityManager();
		EntityTransaction et=em.getTransaction();
			et.begin();
			em.persist(std);
			et.commit();
			return "record Inserted";
				
		}
		public Student updatestd(Student std) {
			EntityManager em=emf.createEntityManager();
			EntityTransaction et=em.getTransaction();
			et.begin();
			std=em.merge(std);
			et.commit();
			return std;
			
		}
		public void deleteStudent(Student std) {
			EntityManager em=emf.createEntityManager();
			EntityTransaction et=em.getTransaction();
			et.begin();
			em.merge(std);
			em.remove(std);
			et.commit();
		}	
		public Student findStudenBytId (int id) {
			EntityManager em=emf.createEntityManager();
			return em.find(Student.class,id);
		}
		public List<Student> findAllstudent(){
			EntityManager em=emf.createEntityManager();
			TypedQuery<Student> result=em.createQuery("select std from Student std" ,Student.class);
		    return result.getResultList();
		}
}
