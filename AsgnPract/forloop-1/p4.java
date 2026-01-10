//WAP to print even numbers from 1 to N. where N is user given numbers
import java.util.*;
class Even{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter how many even number you want:");
		int num = sc.nextInt();
		for(int i = 0 ; i <= num ; i++){
			if(i%2 == 0){
				System.out.print(i+",");
			}
		}
		System.out.println();
	}
}
