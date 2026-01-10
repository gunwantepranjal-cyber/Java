import java.util.*;
class Pattern{
	public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
	System.out.println("Enter rows:");
	int row = sc.nextInt();
	int num = 1;
	for(int i = 1; i <= row ; i++){
		for(int j = 1 ; j <= i ; j++){
			System.out.print(num+"\t");
			num++;
		
	         }
		System.out.println();
	}
	}
}
