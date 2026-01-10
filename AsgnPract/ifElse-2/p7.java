import java.util.*;
class p7{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter cost price:");
		int cost = sc.nextInt();

		System.out.println("Enter selling price:");
		int sell = sc.nextInt();

		if(cost < sell){
			System.out.println("profit of "+(sell-cost));
		}
		else{
			System.out.println("loss of "+(cost-sell));
		}
	}
}

