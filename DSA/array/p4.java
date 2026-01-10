class Program4{
	static void countEle(int arr[]){
         int i = 0;
	 while(i< arr.length){
		 arr[i] = arr[arr.length-i-1];
		 i++;
	 }
	 for(i = 0 ; i < arr.length ; i++){
		 System.out.println(arr[i]);
	 }
	 

	}
	public static void main(String[] args){

		int arr[] = new int[]{3,6,5,3,1,8};
		countEle(arr);
	}
}
