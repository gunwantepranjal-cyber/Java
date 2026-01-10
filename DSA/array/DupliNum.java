import java.util.*;
class SortNum{
	static int[] sortnum(int arr[]){
	  int arr1[] = new int[3];
	  int index = 0;
         for(int i = 0 ; i  < arr.length-1 ; i++){
           Arrays.sort(arr);
	   if(index < arr.length){
	   if(arr[i] == arr[i+1]){
             arr1[index] = arr[i];
	     index++;
	   }
	   }
	
	}
	return arr1;
	}
	public static void main(String[] args){

           int arr[] = new int[]{0,2,1,2,0,1};
	   int arr2[]=sortnum(arr);
	   for(int i = 0 ; i < arr2.length ; i++){
		   System.out.println(arr2[i]);
	   }
	
	}
}
