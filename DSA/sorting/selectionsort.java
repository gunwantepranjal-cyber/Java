class Selection{
      static void selectionsort(int arr[]){
       for(int i = 0 ; i < arr.length-1 ; i++){
         int min = i;
	 for(int j = i + 1 ; j < arr.length ; j++){
               if(arr[j] < arr[min]){
                    min = j;
	       }
	 }
                    int temp = arr[i];
		    arr[i] = arr[min];
		    arr[min] = temp;
       }


      }
		      
      public static void main(String[] args){
       int arr[] = new int[]{12,45,1,2,89,0,13,3};
       for(int i = 0 ; i < arr.length ; i++){
	       System.out.print(arr[i] + " ");
       }
       selectionsort(arr);
       System.out.println();
       System.out.println("Array after sorting:");
       for(int i = 0 ; i < arr.length ; i++){
	       System.out.println(arr[i]);
       }
       
			       
      }
}
