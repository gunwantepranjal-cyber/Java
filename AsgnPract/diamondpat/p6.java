import java.util.*;
class Pattern{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter rows:");
		int rows = sc.nextInt();
		int col = 0;
		int space;
		for(int i = 1 ; i < rows * 2 ; i++){
		       if(i<=rows){
		        space = rows - i;
			col = i*2-1;
		       }
		       else{
			       space = i - rows;
			       col =  col - 2;
		       }
		       for(int sp = 1 ; sp<= space ; sp++){
			       System.out.print("\t");
		       }
		       for(int j = 1 ; j <= col ; j++){
			     if(i>rows){
				     System.out.print(i-rows+1+"\t");
			     }
			     else{
				     System.out.print(rows-i+1+"\t");
			     }
		       }
		       System.out.println();		      
		}
	}
}

		
