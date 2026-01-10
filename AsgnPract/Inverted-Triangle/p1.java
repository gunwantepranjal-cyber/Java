import java.util.*;
class Inverted{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter num:");
		int rows = sc.nextInt();
		for(int i = 1; i <= rows ; i++){
                   int num = i;
		   for(int j = 1 ; j <= rows-i+1 ;j++){
			   System.out.print(num+"\t");
			   num++;
		   }
		   System.out.println();
		}
	}
}
