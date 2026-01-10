//WAP to print the count of odd numbers.
import java.util.*;
class OddCout{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter number:");
		int num = sc.nextInt();
		int count = 0;
		for(int i = 0 ; i <= num ; i++){
			if(i%2 == 1){
				count++;
			}
		}
		System.out.println("Count of odd number is:"+count);
	}
}
