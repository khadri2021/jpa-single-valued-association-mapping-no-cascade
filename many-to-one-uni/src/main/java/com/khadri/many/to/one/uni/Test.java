package com.khadri.many.to.one.uni;

import java.util.List;
import java.util.Scanner;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class Test {

	private static EntityManagerFactory entityManagerFactory = Persistence
			.createEntityManagerFactory("PERSISTENCE_UNIT");

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		Test app = new Test();

		boolean decision = false;

		do {

			System.out.println(String.format("Please select opearation type :(1,2,3,4,5,6) %s",
					List.of("1.INSERT-EMP", "2.UPDATE-EMP", "3.MOVE-EMP-TO-DEPARTMENT", "4.MERGE-DETACHED-EMPLOYEE",
							"5.REMOVE-EMPLOYEE", "4.REMOVE-DEPARTMENT")));

			int operationType = sc.nextInt();

			switch (operationType) {

			case 1: {
				System.out.println(String.format("%s Operation Starts", operationType));
				app.insertEmp();
				System.out.println(String.format("%s Operation Ends", operationType));
				break;
			}
			case 2: {
				System.out.println(String.format("%s Operation Starts", operationType));

				System.out.println("Employee Id");
				int id = sc.nextInt();
				app.updateEmp(id);
				System.out.println(String.format("%s Operation Ends", operationType));
				break;
			}
			case 3: {
				System.out.println(String.format("%s Operation Starts", operationType));

				System.out.println("Employee Id");
				int empId = sc.nextInt();

				System.out.println("Department Id");
				int deptId = sc.nextInt();

				app.moveEmpToDifferentDepartment(empId, deptId);

				System.out.println(String.format("%s Operation Ends", operationType));
				break;
			}
			case 4: {
				System.out.println(String.format("%s Operation Starts", operationType));
				app.mergeDetachedEmployee();

				System.out.println(String.format("%s Operation Ends", operationType));
				break;
			}
			case 5: {
				System.out.println(String.format("%s Operation Starts", operationType));
				System.out.println("Employee Id");
				int empId = sc.nextInt();

				app.removeEmployee(empId);

				System.out.println(String.format("%s Operation Ends", operationType));
				break;
			}
			case 6: {
				System.out.println(String.format("%s Operation Starts", operationType));

				System.out.println("Department Id");
				int deptId = sc.nextInt();

				app.removeDepartment(deptId);

				System.out.println(String.format("%s Operation Ends", operationType));
				break;
			}

			}
		} while (decision);

	}

	private void insertEmp() {

		Department dept = new Department();
		dept.setName("manager");

		Employee emp1 = new Employee();
		emp1.setName("jhon");
		emp1.setSalary(15000.98);
		emp1.setDepartment(dept);

		Employee emp2 = new Employee();
		emp2.setName("jhon");
		emp2.setSalary(15000.98);
		emp2.setDepartment(dept);

		EntityManager em = entityManagerFactory.createEntityManager();

		em.getTransaction().begin();

		em.persist(dept);
		em.persist(emp1);
		em.persist(emp2);

		em.getTransaction().commit();

	}

	private void updateEmp(int id) {

		EntityManager em = entityManagerFactory.createEntityManager();

		em.getTransaction().begin();

		// updating an existing employee
		// managed entity
		Employee employee = em.find(Employee.class, id);

		if (employee != null) {
			employee.setSalary(30000.98);
		}

		em.getTransaction().commit();

	}

	private void moveEmpToDifferentDepartment(int empId, int newDeptId) {

		EntityManager em = entityManagerFactory.createEntityManager();

		em.getTransaction().begin();

		// get the employee
		Employee employee = em.find(Employee.class, empId);

		// get the department
		Department department = em.find(Department.class, newDeptId);

		// update the new dept link
		if (employee != null && department != null) {
			employee.setDepartment(department);
		}

		em.getTransaction().commit();

	}

	private void mergeDetachedEmployee() {

		EntityManager em = entityManagerFactory.createEntityManager();

		em.getTransaction().begin();

		Department dept = new Department();
		dept.setId(0);
		dept.setName("IT");

		Employee detachedEmp = new Employee();
		detachedEmp.setId(5);
		detachedEmp.setName("jhon");
		detachedEmp.setSalary(35000.98);
		detachedEmp.setDepartment(dept);

		if (detachedEmp.getDepartment().getId() == 0) {
			em.persist(detachedEmp.getDepartment());
		}

		em.merge(detachedEmp);

		em.getTransaction().commit();

	}

	private void removeEmployee(int empId) {

		EntityManager em = entityManagerFactory.createEntityManager();

		em.getTransaction().begin();

		// get the employee
		Employee employee = em.find(Employee.class, empId);

		if (employee != null)
			em.remove(employee); // many side (no issue)

		em.getTransaction().commit();

	}

	private void removeDepartment(int deptId) {

		EntityManager em = entityManagerFactory.createEntityManager();

		em.getTransaction().begin();

		// get the Department
		Department department = em.find(Department.class, deptId);

		// one side (dangerous-why it makes orphan records in dependent table)
		if (department != null) {

			List<Employee> listOfEmployees = em
					.createQuery("SELECT e FROM Employee  e WHERE e.department = :dept", Employee.class)
					.setParameter("dept", department).getResultList();

			// manaully delete all employees to avoid orphange records
			for (Employee employee : listOfEmployees) {
				em.remove(employee);
			}

			em.remove(department);

		}

		em.getTransaction().commit();

	}
}
