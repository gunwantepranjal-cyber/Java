class Program2{
	static int CountEle(int arr[]){
		int k = 10;
		int count = 0;
		for(int i = 0 ; i < arr.length ; i++){
			for(int j = 0 ; j < arr.length ; j++){
				if(i!=j){
					if(arr[i]+arr[j] == k){
						count++;
						break;
					}
				}
			}
		}
		return count;
	}
	public static void main(String[] args){
		int arr[] = new int[]{3,5,2,1,-3,7,8,15,6,13};
		int ele =  Program2.CountEle(arr);
		System.out.println(ele);
	}
}
