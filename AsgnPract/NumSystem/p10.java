import java.util.*;
class NumberSys{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter number:");
  		int num = sc.nextInt();
		int result = num;
		int temp = 0;
		while(result>0){
			int res = result % 10;
			temp = res+temp*10;
			result = result / 10;	
		}
		if(temp == num){
			System.out.println(num+" is Palindrome");
		}
		else{
			System.out.println(num+ " is not Palindrome");
		}
	}
}
