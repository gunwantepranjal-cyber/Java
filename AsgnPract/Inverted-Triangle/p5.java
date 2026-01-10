import java.util.*;
class Inverted{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter num:");
		int rows = sc.nextInt();
		for(int i = 1; i <= rows ; i++){
                   int num = 65;
		   int num1 = 97; 
		   for(int j = 1 ; j <= rows-i+1 ;j++){
			   if(i%2 != 0){
			    System.out.print((char)num+"\t");
			    num++;
			   }
			   else{
			    System.out.print((char)num1+"\t");
			    num1++;
			   }

		   }
		   System.out.println();
		}
	}
}
