// D D D D
// 3 3 3 3
// B B B B
// 1 1 1 1
import java.util.*;
class Pattern{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter rows:");
		int row = sc.nextInt();
		int lett = 64;
		int res = row;
		for(int i = 1 ; i <= row ; i++){
			for(int j = 1 ; j <= row ; j++){
				if(i % 2 != 0){
					System.out.print((char)(lett+row)+"\t");
				}
				else{
					System.out.print(res+"\t");
				}
			}
			System.out.println();
			lett--;
			res--;
		}
	}
}
