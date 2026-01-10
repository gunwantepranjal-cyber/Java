//WAP to print the table of 'N' in reverse order.where N is user given number.
import java.util.*;
class Reverse{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number:");
		int num = sc.nextInt();
		for(int i = 10 ; i >= 1 ; i--){
			System.out.println((num+"X"+i)+ "="+(num*i));
		}
	}
}

