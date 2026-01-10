class Program3{
	static int CountEle(int arr[],int s , int e){
	int sum = 0;
	if(s<=e){
		for(int i = s ; i <= e ; i++){
			sum = sum + arr[i];
         	}
	}
	else{
		System.out.println("starting value must beless than ending value");
	}
		return sum;
	}
	public static void main(String[] args){
		int s = 1;
		int e = 3;
		int arr[] = new int[]{-3,6,2,4,5,2,8,-9,3,1};
		int ele = CountEle(arr,s,e);
		System.out.println(ele);
	}
}
