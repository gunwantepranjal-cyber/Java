class Demo{
        static	int TransCount(int arr[]){
        for(int i = 0 ; i <  arr.length ; i++){
		if(arr[i] == 1){
			System.out.println(i);
			return 0;
		}
	}
	return -1;
	}
	public static void main(String[] args){
		int arr[] = new int[]{0,0,0,1,1};
		int res = TransCount(arr);
		if(res== -1){
			System.out.println("-1");
		}
	}
}
			
