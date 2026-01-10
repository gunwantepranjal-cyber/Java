//D  C  B  A
//1  2  3  4
//D  C  B  A
//1  2  3  4
import java.util.*;
class Pattern{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter rows:");
		int rows = sc.nextInt();
		for(int i = 1 ; i <= rows ; i++){
			int lett = 64+rows;
			for(int j = 1 ; j <= rows ; j++){
                               if(i % 2 != 0){
				       System.out.print((char)lett+"\t");
			       }
			       else{
				       System.out.print(j+"\t");
			       }
			       lett--;
			}
			System.out.println();
		}
	}
}

