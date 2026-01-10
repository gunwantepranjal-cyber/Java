import java.util.*;
class NumberSys{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter numbers:");
		int num = sc.nextInt();
		int result = num;
		while(result>0){
		       int res = result % 10;
		       result = result / 10;
		       System.out.print(res+",");
		}
                System.out.println();
	}
}
