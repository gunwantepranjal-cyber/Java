//16  15  14  13
//12  11  10  9
//8   7   6   5
//4   3   2   1
import java.util.*;
class Pattern{
	public static void main(String[] args){
		Scanner  sc = new Scanner(System.in);
		System.out.println("Enter rows:");
		int row = sc.nextInt();
	        int num = row * row;
		for(int i = 1 ; i <= row ; i++){
			for(int j =  1 ; j <= row ; j++){
				System.out.print(num+"\t");
				num--;
			}
			System.out.println();
		}
	}
}


