//WAP  to print the odd no.from 1- N where N is user given numbers
import java.util.*;
class Odd{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter how many odd number you want:");
		int num = sc.nextInt();
		for(int i = 0 ; i < num; i++){
			if(i%2==1){
				System.out.print(i+",");

			}

		}
		System.out.println();
	}
}
