import java.util.*;
class Pattern{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter string:");
		String str = sc.next();
		System.out.println("Enter no.of rows and column:");
		int num = sc.nextInt();
		for(int i = 1 ; i <= num ; i++){
			for(int j = 1 ; j <= num ; j++){
				System.out.print(str+" ");
			}
			System.out.println();
		}
	}
}



