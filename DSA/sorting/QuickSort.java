class QuickSort{

             static int partition(int arr[] , int start , int end){
              int pivot = arr[end];
	      int pivotIndex = start - 1;
	      for(int j = start ; j < end ; j++){
                   if(arr[j] < pivot){
   				pivotIndex++;
				int temp = arr[j] ;
				arr[j] =  arr[pivotIndex];
				arr[pivotIndex] = temp;
		   }


	      }
	      pivotIndex++;
	      
	      int temp = arr[pivotIndex];
	      arr[pivotIndex] = arr[end];
	      arr[end] = temp;

	      return pivotIndex;



	     }
	     static void quicksort(int arr[]  , int start , int end){
                  if(start >= end){
                     return;
		  }
		  int pivotIndex = partition(arr,start,end);
		  quicksort(arr , start , pivotIndex - 1);
		  quicksort(arr , pivotIndex + 1 , end);


	     }
             public static void main(String[] args){
                   int arr [] = new int[] {4,7,1,0,2,1};
		   int start = 0 ;
		   int end = arr.length - 1;
		   for(int i = 0 ; i  < arr.length  ; i++){
			   System.out.println(arr[i]);
		   }
		   quicksort(arr, start , end);
		   System.out.println("array after sorting:");
		   for(int i = 0 ; i < arr.length ; i++){
			   System.out.println(arr[i]);
		   }

	     }

}
