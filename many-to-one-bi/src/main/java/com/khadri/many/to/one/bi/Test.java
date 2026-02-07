package com.khadri.many.to.one.bi;

import java.util.List;
import java.util.Scanner;

public class Test {
	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		Test app = new Test();

		boolean decision = false;

		do {

			System.out.println(String.format("Please select opearation type:%s", List.of("INSERT-EMP", "INSERT-DEPT",
					"SELECT-EMP", "SELECT-DEPT", "UPDATE-DEPT-BY-EMP", "UPDATE-EMP-BY-DEPT", "DELETE-EMP")));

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
			case "UPDATE-DEPT-BY-EMP": {
				System.out.println(String.format("%s Operation Starts", operationType));
				System.out.println("Please enter emp id");
				int id = sc.nextInt();

				System.out.println("Please enter department new name");
				String newName = sc.next();

				app.updateDeptByUsingEmp(id, newName);
				System.out.println(String.format("%s Operation Ends", operationType));
				break;
			}
			case "UPDATE-EMP-BY-DEPT": {
				System.out.println(String.format("%s Operation Starts", operationType));
				System.out.println("Please enter dept id");
				int id = sc.nextInt();

				System.out.println("Please enter employee new name");
				String newName = sc.next();

				app.updateEmpByUsingDept(id, newName);
				System.out.println(String.format("%s Operation Ends", operationType));
				break;
			}
			case "DELETE-EMP": {
				System.out.println(String.format("%s Operation Starts", operationType));
				System.out.println("Please enter emp id");
				int id = sc.nextInt();
				app.deleteEmp(id);
				System.out.println(String.format("%s Operation Ends", operationType));
				break;
			}

			}

			System.out.println("Do you want to continue ? (yes/no)");
			String isContinue = sc.next();

			if (isContinue.equalsIgnoreCase("yes")) {
				decision = true;
			} else if (isContinue.equalsIgnoreCase("no")) {
				decision = false;
			} else {
				decision = false;
			}

		} while (decision);

	}

	private void insertEmp() {

		EmployeeRepository repository = new EmployeeRepository();

		Department dept = new Department();
		dept.setName("clerk");

		Employee emp1 = new Employee();
		emp1.setName("allen");
		emp1.setSalary(35000.98);
		emp1.setDepartment(dept);
		
		Employee emp2 = new Employee();
		emp2.setName("manoj");
		emp2.setSalary(111000.98);
		emp2.setDepartment(dept);
		
		dept.addEmployees(emp1);
		dept.addEmployees(emp2);

		repository.insertEmployee(emp1,emp2);

	}

	private void updateDeptByUsingEmp(int id, String name) {

		EmployeeRepository repository = new EmployeeRepository();

		repository.updateDeptDetailsByUsingEmp(id, name);

	}

	private void insertDept() {

		EmployeeRepository repository = new EmployeeRepository();

		Department dept = new Department();
		dept.setName("HR");

		Employee emp1 = new Employee();
		emp1.setName("John");
		emp1.setSalary(15000);

		Employee emp2 = new Employee();
		emp2.setName("Ravi");
		emp2.setSalary(20000);

		dept.addEmployees(emp1);
		dept.addEmployees(emp2);
 

		repository.insertDepartment(dept);

	}

	private void updateEmpByUsingDept(int id, String name) {

		EmployeeRepository repository = new EmployeeRepository();

		repository.updateEmpDetailsByUsingDept(id, name);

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

	private void deleteEmp(int id) {

		EmployeeRepository repository = new EmployeeRepository();

		repository.deleteEmployee(id);
		System.out.println("==================RESULT==================>");

		System.out.println("<==================RESULT==================");

	}

}
