import java.util.*;
class UserInput{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter size of an array:");
		int size = sc.nextInt();
		int arr1[] = new int[size];
		System.out.println("Enter array elements:");
		for(int i = 0 ; i < arr1.length ; i++){
			arr1[i] = sc.nextInt();
		}
		System.out.println("Array elements are:");
		for(int i = 0 ; i < arr1.length ; i++){
			System.out.println(arr1[i]);
		}
	}
}
