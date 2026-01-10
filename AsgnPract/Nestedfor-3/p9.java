//12 11 10 
//9  8  7
//6  5  4
import java.util.*;
class Pattern{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter rows:");
		int rows = sc.nextInt();
		int res = rows * (rows+1);
		for(int i = 1 ; i <= rows ; i++){
			for(int j = 1 ; j <= rows ; j++){
			      System.out.print(res+"    ");
			      res--;
			}
			System.out.println();
		}
	}
}
			





