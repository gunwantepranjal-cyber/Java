import java.util.*;
class Triangle{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter rows:");
		int rows = sc.nextInt();
		for(int i = 1; i <= rows ; i++){
			 int ch = 96 + rows;
			 int num = rows;
			 for(int j = 1 ; j <= i ; j++){
				 if(i % 2!=0){
					 System.out.print((char)ch+"\t");
					 ch--;
				 }
				 else{			
					 System.out.print(num+"\t");
					 num--;
				 }
			 }
			 System.out.println();
		}
	}
}


