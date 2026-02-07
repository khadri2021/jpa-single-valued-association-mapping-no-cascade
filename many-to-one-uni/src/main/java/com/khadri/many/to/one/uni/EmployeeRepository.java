package com.khadri.many.to.one.uni;
 
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class EmployeeRepository {

	private static EntityManagerFactory entityManagerFactory = Persistence
			.createEntityManagerFactory("PERSISTENCE_UNIT");

	public void insertEmployee(Employee emp) {
		EntityManager em = entityManagerFactory.createEntityManager();
		em.getTransaction().begin();

		em.persist(emp.getDepartment());
		em.persist(emp);

		em.getTransaction().commit();
	}

	public void insertDepartment(Department department) {
		EntityManager em = entityManagerFactory.createEntityManager();
		em.getTransaction().begin();

		em.persist(department);

		em.getTransaction().commit();
	}

	public Employee selectEmployee(int id) {
		EntityManager em = entityManagerFactory.createEntityManager();

		return em.find(Employee.class, id);

	}

	public Department selectDepartment(int id) {
		EntityManager em = entityManagerFactory.createEntityManager();

		return em.find(Department.class, id);

	}
}