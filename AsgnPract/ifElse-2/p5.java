import java.util.*;
class p5{
	public static void main(String[] args){
		System.out.println("Enter number in float:");
		Scanner sc = new Scanner(System.in);
		float num = sc.nextFloat();
		if(num%6==0){
			System.out.println(num+" is divisible by 6");
		}
		else{
			System.out.println(num+" is not divisible by 6");
		}
	}
}
