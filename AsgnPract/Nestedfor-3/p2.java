//D C B A
//A B C D
//D C B A
//A B C D
import java.util.*;
class Pattern{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter rows:");
		int row = sc.nextInt();
		//boolean flag = true;
		for(int i = 1 ; i <= row ; i++){
			int num = 64;
		     for(int j = 1 ; j <= row ; j++){
			 if(i % 2 != 0){
				 System.out.print((char)(num+row)+" ");
				 num--;
			 }
			 else{
				 System.out.print((char)(num+1)+" ");
				 num++;
			 }
		     }
			System.out.println();
			
		}
	}
}

