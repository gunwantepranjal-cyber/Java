import java.util.*;
class Demo{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter society name:");
		String st = sc.nextLine();

		System.out.println("Enter wing:");
		char wing = sc.next().charAt(0);

		System.out.println("Enter rent:");
		float rent = sc.nextFloat();

		System.out.println(st);
		System.out.println(wing);
		System.out.println(rent);
	}
}
