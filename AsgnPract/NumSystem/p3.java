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
		if(flag){
			System.out.println(num+" not composite");
		}
		else{
			System.out.println(num+" composite");
		}

	}
}
