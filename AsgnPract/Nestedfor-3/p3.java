//1 5 9  13 
//2 6 10 14
//3 7 11 15
//4 8 12 16
import java.util.*;
class Pattern{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the  row");
		int num = sc.nextInt();
		for(int i = 1 ; i <= num ; i++){
                     int num2 = i;
			for(int j = 1 ; j <= num ; j++){
				System.out.print(num2+"\t");
				num2 = num2 + num;
			}
		        System.out.println();
                }
	}
}
