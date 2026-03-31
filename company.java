import java.util.*;
	
class Employee{
	private String employeeName;	
	private double employeeSalary;

	public void readEmployeeData(){
		
		Scanner sc=new Scanner(System.in);

		System.out.print("Enter the Employee name=");
		employeeName=sc.nextLine();
		
		System.out.println("Enter Salary of Employee=");
		employeeSalary=sc.nextDouble();
	}	
	
	public void displayEmployeeData(){
		System.out.println("Name="+ employeeName);
		System.out.println("Salary="+ employeeSalary);
	}
}
	
	public class company{
		public static void main(String args[])
	{
		Employee emp1=new Employee();

		emp1.readEmployeeData();
		emp1.displayEmployeeData();
	}
}
	