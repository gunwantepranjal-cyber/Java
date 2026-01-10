//1  2  9   4
//25 6  49  8
//81 10 121 12
//169 14 225 16
import java.util.*;
class Pattern{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter row:");
		int row = sc.nextInt();
		int num = 1;
		for(int i = 1 ; i <= row ; i++){
			for(int j = 1 ; j <= row ; j++){
				if(j % 2 == 0){
					System.out.print(num*1+"\t");
					num++;
				}
				else{
					System.out.print(num*num+"\t");
					num++;
				}
			}
			System.out.println();
		}
	}
}

