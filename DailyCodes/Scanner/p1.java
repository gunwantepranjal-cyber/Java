import java.util.*;
class flat{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter name:");
		String socName = sc.next();
		
		System.out.println("Enter wing:");
		char wing = sc.next().charAt(0);

		System.out.println("Enter flatNo:");
		int flatNo = sc.nextInt();

		System.out.println("Enter rent:");
		float rent = sc.nextFloat();

		System.out.println(socName);
		System.out.println(wing);
		System.out.println(flatNo);
		System.out.println(rent);
	}
}
