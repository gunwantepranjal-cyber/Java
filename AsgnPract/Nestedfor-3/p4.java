//1 2 3 4
//2 4 6 8
//3 6 9 12
import java.util.*;
class Pattern{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter rows:");
		int rows = sc.nextInt();
		for(int i = 1; i <= rows ; i++){
		       int num = i;
	           for(int j = 1 ; j <= rows ; j++){
	              System.out.print(num+"\t");
                       num = num + i;
	            }
		   System.out.println();
		}
        }
}

