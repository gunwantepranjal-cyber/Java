import java.util.*;
class Triangle{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter rows:");
		int num = sc.nextInt();
		for(int i = 1 ; i <= num ; i++){
			int num1 = num-i+1;
			for(int j = 1 ; j <= i ; j++){
				System.out.print(num1+"\t");
				num1 = num1+(num-i+1);
			}
			System.out.println();
		}
	}
}	

