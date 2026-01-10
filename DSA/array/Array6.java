class Demo{
	static int countEle(int arr[]){
		int count = 0;
		for(int i = 0 ; i < arr.length ; i++){
			int num = 0;
			int res = arr[i];
			while(res>0){
				 num = num * 10 + res %10;
				 res   = res/10; 
			
			}	
			if(arr[i] == num){
				count++;
			}
		}
		return count;
	}
	public static void main(String[] args){
        int arr[] = {121,345,232,565};
	int num = countEle(arr);
	if(num != 0){
		System.out.println(num);
	}
	else{
		System.out.println("-1");
	}

	}
}
