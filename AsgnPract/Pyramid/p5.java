import java.util.*;
class Pattern{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter rows:");
		int rows = sc.nextInt();
		for(int i = 1 ; i <= rows ; i++){
			int ch1 = 65;
			int ch2 = 97;
			for(int sp = 1 ; sp <= rows-i ;sp++){
				System.out.print("\t");
			}
			for(int j = 1 ; j <= i*2-1 ; j++){
				if(i%2!=0){
				 System.out.print((char)ch1+"\t");
				 ch1++;
				}
				else
				{
					System.out.print((char)ch2+"\t");
					ch2++;
				}
			}
			System.out.println();
		}
	}
}
