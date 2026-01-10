//1A 2B 3C
//3C 2B 1A
//1A 2B 3C
import java.util.*;
class Pattern{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter rows:");
		int row = sc.nextInt();
		for(int i = 1 ; i <= row ; i++){
			int lett = 65;
			int res = row;
			for(int j = 1; j <= row ; j++){
			
				if(i % 2 != 0){
					System.out.print(j+""+(char)lett+" ");
					lett++;
				}
				else{
					
					System.out.print(res+""+(char)(lett+row-1)+" ");
					res=res-1;
					lett--;
				}
			}
			System.out.println();
		}
	}
}
