import java.util.*;
class Inverted{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter num:");
		int rows = sc.nextInt();
		int num = (rows+1)*rows;
		for(int i = 1; i <= rows ; i++){
		   for(int j = 1 ; j <= rows-i+1 ;j++){
			   System.out.print(num+"\t");
			   num -= 2;
		   }
		   System.out.println();
		}
	}
}
