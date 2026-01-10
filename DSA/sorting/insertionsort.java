class Insertion{
	static void insertionsort(int arr[]){
           for(int i = 1 ; i < arr.length ; i++){
		   int key = arr[i];
		   int j = i - 1;
		   while(j>=0 && arr[j] > key){
			   arr[j+1] = arr[j];
			   j--;
		   }
		   arr[j+1] = key;
	   }
	}
       public static void main(String[] args){
        int arr [] = new int[]{12,67,89,1,2,0};
	for(int i = 0 ; i < arr.length ; i++){
		System.out.println(arr[i]);
	}
	insertionsort(arr);
			
		System.out.println();
	
	for(int i = 0 ; i < arr.length ; i++){
		System.out.println(arr[i]);
	}
	

       }
}
