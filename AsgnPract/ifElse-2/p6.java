import java.util.*;
class p6{
	public static void main(String[] args){
		System.out.println("Enter age:");
		Scanner sc = new Scanner(System.in);
		int age = sc.nextInt();

		if(age>=18){
			System.out.println("you are eligible for voting");
		}
		else{
			System.out.println("you are not eligible for voting");
		}
	}
}
