import java.util.*;
class p1{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter color:");
		String color = sc.next();

		switch(color){
			case "red" : System.out.println("stop");
				     break;
		 	case "green" : System.out.println("go");
				       break;
			case "yellow" : System.out.println("warns red will appear");
					break;
		        default:System.out.println("No such color present in trafic signal");
		}
	}
}
