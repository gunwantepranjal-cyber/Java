import java.util.*;
class p9{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter value of a:");
		int a = sc.nextInt();

		System.out.println("Enter value of b:");
		int b = sc.nextInt();

		System.out.println("Enter value of c:");
		int c = sc.nextInt();

		int res = a*a + b*b;

		if(res == c*c){
			System.out.println("It is pythagorean triplet");
		}
		else{
			System.out.println("It is not pythagorean triplet");
		}
	}
}
