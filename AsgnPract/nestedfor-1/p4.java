import java.util.*;
class Pattern{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter number:");
		int num = sc.nextInt();
		int num1 = 1;
		for(int i = 1 ; i <= num ; i++){
			for(int j = 1 ; j <= num ; j++){
				System.out.print(num1+" ");
				num1++;
			}
			System.out.println();

		}
	}
}

		
