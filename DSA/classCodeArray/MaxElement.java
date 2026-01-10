//given an array of size N
//arr = [3,4,5,1,2,7,9,8]
//fint maximum element upto given index
//Input
//index = 3        output = 5; 
//index = 6        output = 9;
//index = 1        output = 4;

import java.util.*;
class MaxEle{
      static void Maxelement(int arr[]){
      int leftarr[] = new int[arr.length];
      leftarr[0] = arr[0];
      for(int i = 1 ; i < arr.length ; i++){
	      if(arr[i] > leftarr[i-1])
	         leftarr[i] = arr[i];
	      else
		      leftarr[i] = leftarr[i-1];
      }

      System.out.println("Enter Query:");
      Scanner sc = new Scanner(System.in);
      int Q = sc.nextInt();

      for(int i = 0 ; i < Q  ; i++){
	  System.out.println("Enter index:");
          int index = sc.nextInt();
	  System.out.println(leftarr[index]);
      }

      }
      public static void main(String[] args){
      int arr[] = new int[]{3,4,5,1,2,7,9,8};
      Maxelement(arr);
      

      }	      
 
}
