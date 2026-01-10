class Program1{
	static int CountEle(int arr[]){
		int count = 0;
		for(int i = 0 ; i < arr.length ; i++){
			for(int j = 0 ; j < arr.length ; j++){
				if(arr[i] < arr[j]){
				   count++;
				   break;
				}
			}
		}
		return count;
	}
	public static void main(String[] args){
		int arr[]= new int[]{2,5,1,4,8,0,8,1,3,8};
	         int ele = Program1.CountEle(arr);
		 System.out.println(ele);

	}
}
