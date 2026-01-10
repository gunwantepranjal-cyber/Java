import java.util.*;
class Pattern{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter rows:");
		int rows = sc.nextInt();
		int num = rows;
		int res = num;
		for(int i = 1 ; i <= rows ; i++){
			for(int j = 1 ; j <= rows+1-i; j++){
				System.out.print(res+"\t");
				 res  = num + res;
			}
			System.out.println();
			num = rows - i;
			res = num;
		}
	}
}

