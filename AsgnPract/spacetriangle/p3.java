import java.util.*;
class Pattern{
	public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
	System.out.println("Enter rows:");
	int rows = sc.nextInt();
	int ch = 64 + rows;
	for(int i = 1 ; i <= rows ; i++){
		for(int sp = 1 ; sp <= rows-i ; sp++){
			System.out.print("  ");
		}
		for(int j = 1; j <= i ; j++){
			System.out.print((char)ch+" ");
			ch++;
		}
		System.out.println();
		ch = ch - i - 1;
		
	}
  }
}
