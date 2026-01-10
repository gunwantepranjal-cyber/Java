//Given in integer array of size N.
//Build an array rightmax of size N
//leftmax of i contains the maximum for the index 0 to the index  i 
//input:
//Arr:[-3,6,2,4,5,2,8,-9,3,1]
//N = 10;
//output:[8,8,8,8,8,8,8,3,3,1]

class RightMax{
	static void rightmaxArr(int arr[]){
          int rightArr[] = new int[arr.length];
	   int num = arr.length;
	   rightArr[num-1] = arr[num-1];
	  for(int i = num-2 ; i >=0 ; i--){
              if(arr[i] > rightArr[i+1])
		      rightArr[i] = arr[i];
	      else
		      rightArr[i] = rightArr[i+1];
	  }
	  for(int i = 0 ; i < rightArr.length ; i++){
               System.out.print(rightArr[i]+" ");
	  }
	  System.out.println();

	}
        public static void main(String[] args){
          int arr[] = new int[]{-3,6,2,4,5,2,8,-9,3,1};
	  rightmaxArr(arr); 


	}
}
