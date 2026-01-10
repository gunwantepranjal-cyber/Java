import java.util.*;
class p3 {
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter size:");
                String size = sc.next();

		switch(size){
			case "S" : System.out.println("small");
				   break;
			case "XL" : System.out.println("extra large");
				    break;
			case "XXL" : System.out.println("extra extra large");
				     break;
		        case "L" : System.out.println("Large");
				   break;
		        default : System.out.println("size should be capital or S,XL,XXL,L");
		}
	}
}
