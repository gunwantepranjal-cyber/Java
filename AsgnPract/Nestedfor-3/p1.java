//D D D D 
//C C C C
//B B B B
//A A A A
import java.util.*;
class Pattern{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the rows:");
		int row = sc.nextInt();
		int lett = 64;
		for(int i = 1 ; i <= row ; i++){
			for(int j = 1 ; j <= row ; j++){
		        	System.out.print((char)(lett+row)+" ");
			
			}
			System.out.println();
			lett--;
		}
	}
}

