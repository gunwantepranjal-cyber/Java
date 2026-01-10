//Linear search
class LinearSearch{
   static int searchEle(int arr[]){
       int searchEle = 10;
       for(int i = 0 ; i < arr.length ; i++){
         if(arr[i] == searchEle)
		 return i;

       }
       return -1;
  }
  public static void main(String[] args){
   int arr[] = new int[]{12,56,34,23,89,67,90};
   int res = searchEle(arr);
   if(res!= -1)
	   System.out.println("Element found at indes : " +res);
   else
	   System.out.println("Element not found");
  }



}
