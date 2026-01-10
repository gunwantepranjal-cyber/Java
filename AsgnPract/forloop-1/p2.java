//WAP to print the first 'N' whole numbers. where N is user given number
import java.util.*;
class WholeNo{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter how many whole no.you want:");
		int num = sc.nextInt();
		for(int i = 0 ; i <= num ; i++){
	            System.out.print(i+",");
                }
		System.out.println();
	}
}	
