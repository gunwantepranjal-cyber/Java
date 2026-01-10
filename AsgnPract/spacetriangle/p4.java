import java.util.*;
class Pattern{
	public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
	System.out.println("Enter rows:");
	int rows = sc.nextInt();
	for(int i = 1 ; i <= rows ; i++){
		int num = rows;
		for(int sp = 1 ; sp <= rows-i ; sp++){
			System.out.print("\t");
		}
		for(int j = 1; j <= i ; j++){
			System.out.print(num+"\t");
			num = num + rows;
		}
		System.out.println();
	}
  }
}
