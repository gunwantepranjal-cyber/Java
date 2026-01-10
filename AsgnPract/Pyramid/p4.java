import java.util.*;
class Pattern{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter rows:");
		int rows = sc.nextInt();
	//	int num = 1;
		for(int i = 1 ; i <= rows ; i++){
		      int num = 1;
			for(int sp = 1 ; sp <= rows-i ;sp++){
				System.out.print("\t");
			}
			for(int j = 1 ; j <= i*2-1 ; j++){
				System.out.print(num+"\t");
				num++;

			}
			System.out.println();
		}
	}
}
