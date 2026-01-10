class BinarySearch{
  
  static int BinarySearch(int arr[]){
   
   int startIndex = 0 ;
   int endIndex = arr.length-1;
   int searchIndex = 90;

   while(startIndex <= endIndex){
    int midIndex = (startIndex + endIndex )/2;

    if(arr[midIndex] ==  searchIndex)
	    return midIndex;
    else if(arr[midIndex] < searchIndex)
	    startIndex = midIndex + 1;
    else 
	    endIndex = midIndex - 1;
   }
   return -1;

  }
  public static void main(String[] args){
    int arr[] = new int[]{12,23,45,56,67,78,89,90};
    int res = BinarySearch(arr);
    if(res != -1)
	    System.out.println("Element found at index : " + res);
    else
	    System.out.println("Element not found");


  }

}
