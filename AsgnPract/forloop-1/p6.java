//WAP to print the numbers in revers order from " N " - 10 where N is user given number
import java.util.*;
class  Reverse{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter how many numbers you want in reverse order");
		int num = sc.nextInt();
		for(int i = num ; i >= 10  ; i--){
			System.out.print(i+",");
		}
	}

}
