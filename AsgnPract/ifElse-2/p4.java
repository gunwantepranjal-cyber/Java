import java.util.*;
class p4{
	public static void main(String[] args){
		System.out.println("Enter percentage:");
		Scanner sc = new Scanner(System.in);
		float perc = sc.nextFloat();

		if(perc>=91.00){
			System.out.println("IIT/NIT");
		}
		else if(perc>=80.00 && perc <= 90.00){
			System.out.println("VIT/NIT");
		}
		else if(perc>=70.00 && perc < 80.00){
			System.out.println("AISSMS/MIT");
		}
		else{
			System.out.println("sinhagad/zeal");
		}
	}
}
