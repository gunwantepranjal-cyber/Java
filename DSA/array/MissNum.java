// Missing number in array

class MissNum{
    static int finMiss(int arr[]){
      int count = 0;
      for(int i = 0 ; i < arr.length-1 ; i++){
        count = arr[i];
	if(arr[i+1] != count+1){
          return count+1;
	}
      }
      return -1;
    }
    public static void main(String[] args){
       int arr[] = new int[]{1,2,3,4,5,9};
       int num = finMiss(arr);
       System.out.println(num);

    }
}
