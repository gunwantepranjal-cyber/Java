import java.util.*;
class p8{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		int res,eve,odd;
		System.out.print("Enter number 1:");
		int num1 = sc.nextInt();

		System.out.print("Enter number 2:");
		int num2 = sc.nextInt();

		if(num1>=0 && num2>=0){
			res = num1 * num2;
			System.out.println("sum is:"+res);

			switch(res%2){
			
				case 0 :System.out.println("Even number");
					      break;
				case 1:System.out.println("odd number");
					      break;
			}
		}
		else{
			System.out.println("negative number is not allowed");
		}
	}
}
