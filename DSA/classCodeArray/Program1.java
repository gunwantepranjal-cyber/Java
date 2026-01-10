//Given in integ3er array of size N.
//Build an array leftmax of size N
//leftmax of i contains the maximum for the index 0 to the index  i 
//input:
//Arr:[-3,6,2,4,5,2,8,-9,3,1]
//N = 10;
//output:[-3,6,6,6,6,6,8,8,8,8]

class LeftMax{
	static void LeftmaxArr(int arr[]){
          int leftArr[] = new int[arr.length];
	   leftArr[0] = arr[0];
	  for(int i = 1 ; i < arr.length ; i++){
              if(arr[i] > leftArr[i-1])
		      leftArr[i] = arr[i];
	      else
		      leftArr[i] = leftArr[i-1];
	  }
	  for(int i = 0 ; i < leftArr.length ; i++){
               System.out.print(leftArr[i]+" ");
	  }
	  System.out.println();

	}
        public static void main(String[] args){
          int arr[] = new int[]{-3,6,2,4,5,2,8,-9,3,1};
	  LeftmaxArr(arr); 


	}
}
