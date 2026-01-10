import java.util.*;
class Demo{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter employee name:");
		String empName = sc.nextLine();
		
		System.out.println("Enter employee ID:");
		int empID = sc.nextInt();

		System.out.println("Enter employee salary:");
		float empSal = sc.nextFloat();

		System.out.println("Employee name: " +empName);
		System.out.println("Employee ID: " +empID);
		System.out.println("Employee Salary: " +empSal);
	}
}
