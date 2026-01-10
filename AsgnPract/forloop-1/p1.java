//WAP to print first 'N' natural no. where N is user given number
import java.util.*;
class Naturalno{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter how many natural no. you want");
		int num = sc.nextInt();
		for(int i = 1 ; i <= num ; i++){
			System.out.print(i+",");
		}
		System.out.println();
	}
}

