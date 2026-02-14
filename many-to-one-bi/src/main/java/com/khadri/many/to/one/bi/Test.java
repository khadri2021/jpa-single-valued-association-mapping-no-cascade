package com.khadri.many.to.one.bi;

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

			System.out.println(String.format("Please select opearation type :(1,2,3) %s",
					List.of("1.INSERT-EMP", "2.MOVE-EMP-TO-DEPARTMENT", "3.REMOVE-DEPARTMENT")));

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
				int empId = sc.nextInt();

				System.out.println("New Department Id");
				int deptId = sc.nextInt();

				app.moveEmpToDifferentDepartment(empId, deptId);

				System.out.println(String.format("%s Operation Ends", operationType));
				break;
			}
			case 3: {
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

		// NEW STEP FOR BIRECTIONAL
		// WE MUST MANULLY UPDATE THE DEPARTMENTS LIST
		dept.addEmployees(emp1);
		dept.addEmployees(emp2);

		EntityManager em = entityManagerFactory.createEntityManager();

		em.getTransaction().begin();

		// manual persists (No Cascade needed here)
		em.persist(dept);
		em.persist(emp1);
		em.persist(emp2);

		em.getTransaction().commit();

	}

	private void moveEmpToDifferentDepartment(int empId, int newDeptId) {

		EntityManager em = entityManagerFactory.createEntityManager();

		em.getTransaction().begin();

		// get the employee
		Employee employee = em.find(Employee.class, empId);

		// get the new department
		Department newDepartment = em.find(Department.class, newDeptId); // 4 IT

		if (employee != null && newDepartment != null) {
			// get the old department
			Department oldDepartment = employee.getDepartment();// 1 manager

			if (oldDepartment != null) {
				// remove employee from old department
				oldDepartment.getEmployees().remove(employee);
			}

			// update the employee with new department (owning side)

			employee.setDepartment(newDepartment);

			// Add employee to the new department list
			newDepartment.getEmployees().add(employee);

		}

		em.getTransaction().commit();

	}

	private void removeDepartment(int deptId) {

		EntityManager em = entityManagerFactory.createEntityManager();

		em.getTransaction().begin();

		// get the Department
		Department department = em.find(Department.class, deptId);

		// one side (dangerous-why it makes orphan records in dependent table)
		if (department != null) {

			// gives all the employees which associated with department
			for (Employee emp : department.getEmployees()) {
				em.remove(emp);
			}

			em.remove(department);// then remove the department

		}

		em.getTransaction().commit();

	}

}
