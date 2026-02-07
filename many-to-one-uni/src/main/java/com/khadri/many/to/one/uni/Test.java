package com.khadri.many.to.one.uni;

import java.util.List;
import java.util.Scanner;

public class Test {
	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		Test app = new Test();

		boolean decision = false;

		do {

			System.out.println(String.format("Please select opearation type:%s",
					List.of("INSERT-EMP", "INSERT-DEPT", "SELECT-EMP", "SELECT-DEPT")));

			String operationType = sc.next();

			switch (operationType) {

			case "INSERT-EMP": {
				System.out.println(String.format("%s Operation Starts", operationType));
				app.insertEmp();
				System.out.println(String.format("%s Operation Ends", operationType));
				break;
			}
			case "INSERT-DEPT": {
				System.out.println(String.format("%s Operation Starts", operationType));
				app.insertDept();
				System.out.println(String.format("%s Operation Ends", operationType));
				break;
			}

			case "SELECT-EMP": {
				System.out.println(String.format("%s Operation Starts", operationType));
				System.out.println("Please enter employee id");
				int id = sc.nextInt();
				app.selectEmp(id);
				System.out.println(String.format("%s Operation Ends", operationType));
				break;
			}
			case "SELECT-DEPT": {
				System.out.println(String.format("%s Operation Starts", operationType));
				System.out.println("Please enter department id");
				int id = sc.nextInt();
				app.selectDept(id);
				System.out.println(String.format("%s Operation Ends", operationType));
				break;
			}

			}
		} while (decision);

	}

	private void insertEmp() {

		EmployeeRepository repository = new EmployeeRepository();

		Department dept = new Department();
		dept.setName("manager");

		Employee emp = new Employee();
		emp.setName("jhon");
		emp.setSalary(15000.98);
		emp.setDepartment(dept);

		repository.insertEmployee(emp);

	}

	private void insertDept() {

		EmployeeRepository repository = new EmployeeRepository();

		Department dept = new Department();
		dept.setName("manager");
		repository.insertDepartment(dept);

	}

	private void selectEmp(int id) {

		EmployeeRepository repository = new EmployeeRepository();

		Employee selectEmployee = repository.selectEmployee(id);
		System.out.println("==================RESULT==================>");
		System.out.println(selectEmployee);
		System.out.println("<==================RESULT==================");

	}

	private void selectDept(int id) {

		EmployeeRepository repository = new EmployeeRepository();

		Department department = repository.selectDepartment(id);
		System.out.println("==================RESULT==================>");
		System.out.println(department);
		System.out.println("<==================RESULT==================");

	}

}
