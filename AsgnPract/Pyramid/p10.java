import java.util.*;
class Pattern{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter rows:");
		int rows = sc.nextInt();
		int ch = 64+rows;
		for(int i = 1 ; i <= rows ; i++){
			for(int sp = 1 ; sp <= i-1 ; sp++){
				System.out.print("\t");
			}
			for(int j = 1 ; j <=(rows-i)*2+1 ; j++){
				System.out.print((char)ch+"\t");
			}
			ch--;
			System.out.println();
		}
	}
}

