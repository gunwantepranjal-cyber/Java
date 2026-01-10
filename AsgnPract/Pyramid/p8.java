import java.util.*;
class Pattern{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter rows:");
		int rows = sc.nextInt();
		int num = rows;
		for(int i = 1 ; i <= rows ; i++){
			for(int sp = 1 ; sp <= i-1 ; sp++){
				System.out.print("\t");
			}
			for(int j = 1; j <= (rows-i)*2+1 ; j++){
			       System.out.print(num+"\t");
		        }
	                num--;
	                System.out.println();
		}
	}
}	
