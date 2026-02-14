package com.khadri.one.to.one.uni;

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

			System.out.println(String.format("Please select opearation type :(1,2,3) %s", List.of("1.INSERT-EMP")));

			int operationType = sc.nextInt();

			switch (operationType) {

			case 1: {
				System.out.println(String.format("%s Operation Starts", operationType));
				app.insertEmp();
				System.out.println(String.format("%s Operation Ends", operationType));
				break;
			}

			}
		} while (decision);

	}

	private void insertEmp() {

		ParkingSpace space = new ParkingSpace();
		space.setSlot(1);
		space.setLocation(Location.BASE_ONE);

		Employee emp = new Employee();
		emp.setName("jhon");
		emp.setSalary(15000.98);
		
		
		// MANUALLY BIDRECTIONAL SIDES
		emp.setParkingSpace(space);
		space.setEmployee(emp);

		EntityManager em = entityManagerFactory.createEntityManager();

		em.getTransaction().begin();

		em.persist(space);
		em.persist(emp);

		em.getTransaction().commit();

	}

}
