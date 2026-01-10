import java.util.*;
class Triangle{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter rows:");
		int rows = sc.nextInt();
		int num = 1;
		int ch = 97;
		for(int i = 1 ; i <= rows ; i++){
			for(int j = 1 ; j <= i ; j++){
				if(j%2 == 0){
				  System.out.print((char)ch+"\t");
				}
				else{
					System.out.print(num+"\t");
				}
				num++;
				ch++;  
			}
			System.out.println();
		}
	}
}




