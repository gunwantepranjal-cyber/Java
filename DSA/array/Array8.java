class Demo{
	static int countEle(int arr[]){
            int max = arr[0];
	    int arr1[];
	  
	    int count = 0;
	    int count1 = 0;
	    for(int i = 0 ; i < arr.length ; i++){
		    count  = 1;
		    for(int j = 0 ; j < arr.length ; j++){
			    if(i!=j && arr[i] == arr[j]){
				    count++;
				   
			    }
		    
		    }
		    count1 = count;
		    if(count1 > max){
			    max = count;
		    }

        
	    }
	    return max;
	    

	}
	public static void main(String[] args){
	int arr[] = {1,3,0,4,5,8};
	int num = countEle(arr);
	if(num>1){
	System.out.println(num);
	}
	else{
		System.out.println("-1");
	}
	}
}
