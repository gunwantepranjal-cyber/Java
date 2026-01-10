import java.util.*;
class Comp{
	public static void main(String[] args){
                Scanner sc = new Scanner(System.in);
		System.out.println("Enter company1 name:");
		String com1 = sc.next();

		System.out.println("Enter company2 name:");
		String com2 = sc.next();

		System.out.println("Enter company3 name:");
		String com3 = sc.next();

		System.out.println("Enter company4 name:");
		String com4 = sc.next();

		System.out.println("Enter company5 name:");
		String com5 = sc.next();

	        switch(com3){
			case "dell" : System.out.println("dell company");
				      break;
		        case "HP"   : System.out.println("HP");
				      break;
		        case "lenovo" : System.out.println("lenovo");
					break;
			default : System.out.println("invalid");
				  break;
		}

	}
}



		





