//d c b a
//d c b a
//d c b a
//d c b a
import java.util.*;
class Pattern{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter rows:");
		int row = sc.nextInt();
		
		for(int i = 1 ; i <= row ; i++){
			int  lett = 96;
			for(int j = 1 ; j <= row ; j++){
				int res = lett+row;
                                System.out.print((char)res+" ");
				lett--;
			}
			System.out.println();
		}
	}
}


