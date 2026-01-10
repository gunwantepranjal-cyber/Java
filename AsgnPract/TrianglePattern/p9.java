import java.util.*;
class Pattern{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter rows:");
		int rows = sc.nextInt();
		for(int i = 1 ; i <= rows ; i++){
			int ch = 64+rows;
			for(int j = 1 ; j <= rows+1-i; j++){
				System.out.print((char)ch+"\t");
				ch--;
			}
			System.out.println();
		}
	}
}

