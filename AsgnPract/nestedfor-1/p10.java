import java.util.*;
class Pattern{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the rows:");
		int num = sc.nextInt();
		for(int i = 1 ; i <= num ; i++){
			char lett = 'A';
			for(int j = 1 ; j <= num ; j++){
				System.out.print(j+""+lett+" ");
				lett++;
			}
			System.out.println();
		}
	}
}
