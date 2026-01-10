//WAP  to print the first 'N' 3- digit number  where N is user given number
import java.util.*;
class Digits{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter how many three digit number you want:");
		int num = sc.nextInt();
		int num1 = 100;
		for(int i = 0 ; i < num ; i++){
			System.out.print(num1+",");
			num1++;
		}
		System.out.println();
	}
}
