import java.util.*;
class Pattern{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter rows:");
		int num = sc.nextInt();
		char lett = 'A';
		for(int i = 1 ; i <= num ;i++){
			for(int j = 1 ; j <= num ; j++){
				System.out.print(lett+" ");
				lett++;
						}
			System.out.println();
		}
	}
}

