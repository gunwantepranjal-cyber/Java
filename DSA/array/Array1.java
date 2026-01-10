/*class Demo{
        static int CheckSorted(int arr[]){
         for(int i = 0 ; i < arr.length ; i++){
		 for(int j = i+1 ; j < arr.length ; j++){
			 if(arr[i]> arr[j]){
				 return 0;
			 }
		 }
	 }
	 return -1;


	}
	public static void main(String[] args){
	     int arr[] = new int[]{10,9,30,40,50};
	     int res = CheckSorted(arr);
	     if(res == 0){
		     System.out.println("the given array is not sorted");
	     }
	     else{
		     System.out.println("the given array is sorted");
	     }

	}
}*/

class Demo{
	static int CheckSorted(int arr[]){
		int max = arr[0];
		int index = 0;
		for(int i = 0 ; i < arr.length ; i++){
			if(arr[i]>max){
				max = arr[i];
				index = i;
			}
		}
		for(int i = 0 ; i < arr.length-1 ; i++){
                      if(arr[i]>max && i < index || arr[i] > arr[i+1]){
			      return 0;
                           
		      }

		}
		return -1;
	}
	public static void main(String[] args){
		int arr[] = new int[]{0,1,2,3,4};
		int res = CheckSorted(arr);
		if(res == 0){
			System.out.println("the given array is not sorted");
		}
		else{
			System.out.println("the given array is sorted");
		}
	}
}
