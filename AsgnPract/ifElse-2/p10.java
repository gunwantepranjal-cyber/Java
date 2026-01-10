import java.util.*;
class p10{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		System.out.println("Are you doing coding and practice again and again ?");
		boolean  st = sc.nextBoolean();

		if(st==true){
			System.out.println("You will become a good developer");
		}
		else if(st==false){
			System.out.println("You will not become a good developer");
		}
		else{
			System.out.println("not satisfying answer tell only true or false");
		}
	}
}
