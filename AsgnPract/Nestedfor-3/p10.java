//C 2 A
//A 2 C
//C 2 A
import java.util.*;
class Pattern{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter rows:");
		int rows = sc.nextInt();
		for(int i = 1 ; i <= rows ; i++){
		        int num = 1;
			int ch = 64;
			for(int j = 1 ; j <= rows ; j++){
			  if(rows % 2 != 0){
				if(j % 2 == 0){
					System.out.print(num+" ");
				}
				else{
					if(i % 2 != 0){
					    int res = ch + rows;
                                            System.out.print((char)res+" ");
					}
					else{
						int res = ch + j;
						System.out.print((char)res+" ");
						ch = ch+2;
					}
				}
				num++;
				ch--;
			  }
			  else{
				  if(i % 2 != 0){
					 if(j % 2 != 0){
					  int res = ch + rows;
					  System.out.print((char)res+" ");
				         }
				         else{
						 System.out.print(rows-j+1+" ");
					 }
					 ch--;
				}
				else{
				 	 if(j % 2 != 0){
					  int res = ch + j;
					  System.out.print((char)res+" ");
				         }
				         else{
						 System.out.print(num+" ");
					 }
					
					 num++;
					 
				}
			  }
			}
			System.out.println();

		}

	}
}

			





