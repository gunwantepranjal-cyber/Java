class Demo{
	static int CountEle(int arr[],int n){
	for(int i = 0 ; i < arr.length ; i++){
          if(arr[i] == n ){
		  System.out.println(i);
	  }

	}
	return 0;
	}
	public static void main(String[] args){
         int arr[] = new int[]{0,5,3,4,5};
	 int n = 3;
	 CountEle(arr,n);
	}
	
}

