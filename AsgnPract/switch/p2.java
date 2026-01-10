import java.util.*;
class p2{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter grade:");
		char grade = sc.next().charAt(0);

		switch(grade){
			case 'O' : System.out.println("outstanding");
				   break;
			case 'A' : System.out.println("Excellent");
				   break;
			case 'B' : System.out.println("Very good");
				   break;
			case 'C' : System.out.println("good");
				   break;
		        case 'D' : System.out.println("ok");
				   break;
		        default  : System.out.println("grade should be capital or between  O or A,B,C,D");
		}
	}
}

