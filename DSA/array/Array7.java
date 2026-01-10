class Demo{
	static int countEle(int arr[]){
		int count = 0;
		for(int i = 0 ;i < arr.length ; i++){
                      for(int j = 0 ; j < arr.length ;j++){
			      count = 1;
			      if(i!=j){
			      if(arr[i] == arr[j]){
				      count++;
				      break;
			      }
			      }
		      }
		}
		return count;
	}
	public static void main(String[] args){
		int arr[] = {2,4,5,6,4,3,5};
		int num = countEle(arr);
		if(num>1){
		System.out.println(num);
		}
		else{
			System.out.println("-1");
		}

	}
}

