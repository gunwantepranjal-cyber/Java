import java.util.*;
class C2W{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter 1st value:");
		int a = sc . nextInt();
		System.out.println("Enter 2nd value:");
		int b = sc . nextInt();
		System.out.println("1.Addition");
		System.out.println("2.subtraction");
		System.out.println("3.division");
		System.out.println("4.multiplication");
		System.out.println("5.moudulo");
		System.out.println("6.pre increament");
		System.out.println("7.post increament");
		System.out.println("8.Bitwise AND");
		System.out.println("9.Bitwise Or");
		System.out.println("Which operation your want to perform:");
		int choice = sc.nextInt();
		switch(choice){
			case 1:System.out.println("addition is:"+(a+b));
			       break;
                        case 2:System.out.println("subtraction is:"+(a-b));
			       break;
			case 3:System.out.println("division is:"+(a/b));
			       break;
			case 4:System.out.println("multiplication is:"+(a*b));
			       break;
			case 5:System.out.println("modulo is:"+(a%b));
			       break;
			case 6:System.out.println("pre increament of first elementis:"+(++a));
			       break;
			case 7:System.out.println("post increament of second element is:"+(b++));
			       break;
			case 8:System.out.println("Bitwise AND is:"+(a & b));
			       break;
			case 9:System.out.println("Bitwise OR is:"+(a | b));
			       break;
			default:System.out.println("Invalid choice");
		}
	}
}
