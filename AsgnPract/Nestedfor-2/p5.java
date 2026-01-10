//C1  C2 C3
//C4  C5 C6
//C7  C8 C9
import java.util.*;
class Pattern{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter rows:");
		int row = sc.nextInt();
		int num1 = 64 + row;
		int num2 = 1;
		for(int i = 1 ; i <= row ; i++){
			for(int j = 1 ; j <= row ; j++){
				System.out.print((char)num1+""+num2+" ");
				num2++;
			}
			System.out.println();
			
		}
	}
}
