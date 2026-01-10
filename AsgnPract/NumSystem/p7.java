import java.util.*;
class NumberSys{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
	        System.out.println("Enter number:");
		int num = sc.nextInt();
		int result = num;
		int sum = 0;
		while(result>0){
			int res = result % 10;
			result = result / 10;
			if(res%2==0){
				sum = sum + res;
			}
		}
		System.out.println("sum of even digits in "+num+" is "+sum);
	}
}

