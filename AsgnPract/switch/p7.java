import java.util.*;
class p7{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		System.out.println("1)Platinum");
		System.out.println("2)Gold");
		System.out.println("3)Silver");
		System.out.println("4)Bronze");
		System.out.println("5)free");
		System.out.println("Enter your plan:");
		String plan = sc.next();

		switch(plan){
			case "silver" : System.out.println("for the silver plan , the price is 399");
					break;	
			case "gold"   : System.out.println("for the gold plan , the price is 599");
					break;
			case "platinum" : System.out.println("for the platinum plan , the price is 799");
					break;
			case "bronze" : System.out.println("for the bronze plan , the price is 199");
					break;
			case "free"   : System.out.println("for the free plan , the price is 199");
					break;
			default       : System.out.println("invalid input");
		}
	}
}
			
			
			
			
			

