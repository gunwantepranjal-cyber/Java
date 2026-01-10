//3 6 9
//2 5 8
//1 4 7
import java.util.*;
class Pattern{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter rows:");
		int row = sc.nextInt();
		int num = 0;
		for(int i = 1 ; i <= row ; i++){
			int res = row - num;
			for(int j = 1;j <= row ; j++){
				System.out.print(res+" ");
				res  = res + row;
			}
			System.out.println();
			num = num+1;

		}
	}
}
				
