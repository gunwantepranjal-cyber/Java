import java.util.*;
class p8{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter percentage:");
		float perc = sc.nextFloat();

		if(perc>=75){
			System.out.println("First class with distinction");
		}
		else if(perc>=65){
			System.out.println("first class");
		}
		else if(perc>=55){
			System.out.println("second class");
		}
		else if(perc>=45){
			System.out.println("Pass");
		}
		else{
			System.out.println("fail");
		}
	}
}


