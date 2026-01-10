class Demo{
    static void CountEle(int arr[]){
    for(int i = 0 ; i < arr.length ; i++){
	    if(arr[i] == 5){
		    arr[i] = 0;
	    }
    
    }
    for(int i = 0 ; i < arr.length ; i++){
	    System.out.println(arr[i]);
    }
    }
    public static void main(String[] args){
    int arr[] = new int[]{5,7,3,5,5};
    CountEle(arr);
    }
}
