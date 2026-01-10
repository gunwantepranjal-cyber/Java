// 1   4   27   16
// 125 36  343  64
// 729 100 1331 144
// 2197 196 3375 256
import java.util.*;
class Pattern{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter rows:");
		int rows = sc.nextInt();
		int num = 1;
		for(int i = 1 ; i <= rows ; i++){
			for(int j = 1 ; j <= rows ; i++){
				System.out.print(num);
				num++;
				num = num 
