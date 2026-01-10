import java.util.*;
class PairSum{
	static int Pairsum(int arr[] , int sum){
	 int count = 0;
         for(int i = 0 ; i  < arr.length ; i++){
	     for(int j = i+1 ;  j  < arr.length-1  ; j++){
             if(i!=j && arr[i] + arr[j] == sum){
		     count++;
	     }
	 }
	}
	return count;
	}
	public static void main(String[] args){
         int arr[] = new int[]{1,5,7,1};
	 int sum = 6;
	 System.out.println(Pairsum(arr,sum)); 
	}
}
