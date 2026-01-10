//1 3 5 7
//2 4 6 8
//3 5 7 9
//4 6 8 10
import java.util.*;
class Pattern{
	public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
	System.out.println("Enter rows:");
	int row = sc.nextInt();
	for(int i = 1 ; i <= row ; i++){
		int num = i;
		for(int j = 1 ; j  <= row ; j++){
			System.out.print(num+" ");
			num = num+2;
		}
		System.out.println();
	}

   }
}
