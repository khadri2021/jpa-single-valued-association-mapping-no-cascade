package com.khadri.many.to.one.bi;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class EmployeeRepository {

	private static EntityManagerFactory entityManagerFactory = Persistence
			.createEntityManagerFactory("PERSISTENCE_UNIT");

	public void insertEmployee(Employee emp1,Employee emp2) {
		EntityManager em = entityManagerFactory.createEntityManager();
		em.getTransaction().begin();

		em.persist(emp1.getDepartment());
		em.persist(emp2.getDepartment());
		em.persist(emp1);
		em.persist(emp2);

		em.getTransaction().commit();
	}

	public void updateDeptDetailsByUsingEmp(int empId, String newDeptName) {
		EntityManager em = entityManagerFactory.createEntityManager();

		Employee employee = em.find(Employee.class, empId);
		
		em.detach(employee);
		
		employee.getDepartment().setName(newDeptName);

		em.getTransaction().begin();

		em.merge(employee);

		em.getTransaction().commit();
	}

	public void insertDepartment(Department department) {
		EntityManager em = entityManagerFactory.createEntityManager();
		em.getTransaction().begin();

		em.persist(department);

		em.getTransaction().commit();
	}

	public void updateEmpDetailsByUsingDept(int deptId, String newEmpName) {
		EntityManager em = entityManagerFactory.createEntityManager();

		Department department = em.find(Department.class, deptId);
		department.getEmployees().forEach(eachEmp -> {
			eachEmp.setName(newEmpName);
		});

		em.getTransaction().begin();

		em.merge(department);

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

	public void deleteEmployee(int id) {
		EntityManager em = entityManagerFactory.createEntityManager();

		Employee employee = em.find(Employee.class, id);

		em.getTransaction().begin();

		em.remove(employee);

		em.getTransaction().commit();

	}
}