import java.util.*;
class Inverted{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter num:");
		int rows = sc.nextInt();
		int ch = 64+rows+rows;	
		int ch1 = 64+rows+rows+2;
		for(int i = 1; i <= rows ; i++){
		 // int ch = 64+rows+rows;
		//  int ch1 = 64+rows+rows+2;
		   for(int j = 1 ; j <= rows-i+1 ;j++){
			   if(rows%2!=0){
			   System.out.print((char)ch+"\t");
			   ch--;
			   }
			   else{
			   System.out.print((char)ch1+"\t");
			   ch1--;
			   }
		   }
		   System.out.println();
		}
	}
}
