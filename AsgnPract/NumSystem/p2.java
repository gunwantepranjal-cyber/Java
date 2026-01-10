import java.util.*;
class NumberSys{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter numbers:");
		int num = sc.nextInt();
		boolean flag = true;
		for(int i = 2 ; i < num ; i++){
			if(num%i==0){
				flag = false;
				break;
			}
			else{
				flag = true;
			}

		}
		if(flag==false){
			System.out.println(num+" is not prime number");
		}
		else{

			System.out.println(num+" is  prime number");
		}
			
			System.out.println();
	}
}
