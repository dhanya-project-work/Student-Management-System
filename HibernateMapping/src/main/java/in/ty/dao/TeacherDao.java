package in.ty.dao;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.TypedQuery;

import in.ty.entity.Address;
import in.ty.entity.Student;
import in.ty.entity.Teacher;

public class TeacherDao {
	private EntityManagerFactory emf;
	public TeacherDao(EntityManagerFactory emf) {
		this.emf=emf;
	}
	
	public String addTeacher(Teacher t) {
		EntityManager em=emf.createEntityManager();
	EntityTransaction et=em.getTransaction();
		et.begin();
		em.persist(t);
		et.commit();
		return "stored successfully";
	}
	public Teacher updateTeacher(Teacher t) {
		EntityManager em=emf.createEntityManager();
		EntityTransaction et=em.getTransaction();
		et.begin();
		t=em.merge(t);
		et.commit();
		return t;
		
	}
	
	public void deleteTeacher(Teacher t) {
		EntityManager em=emf.createEntityManager();
		EntityTransaction et=em.getTransaction();
		et.begin();
		em.merge(t);
		em.remove(t);
		et.commit();
	}	
	public Teacher findTeacherById(int id) {
		EntityManager em=emf.createEntityManager();
		return em.find(Teacher.class,id);
	}
	
	public List<Teacher> findAllTeacher(){
		EntityManager em=emf.createEntityManager();
		TypedQuery<Teacher> result=em.createQuery("select  t from Teacher t",Teacher.class);
		
		return result.getResultList();
	}


}
