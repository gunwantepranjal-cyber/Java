class BinarySearch{
	  static int BinarySearchEle(int arr[] , int startIndex , int endIndex , int searchEle){
	  if(startIndex > endIndex)
		  return -1;
          int mid = (startIndex + endIndex) / 2;
	  if(arr[mid] == searchEle){
		  return mid;
	  }
	
	  else if(arr[mid] < searchEle){
		return   BinarySearchEle(arr , mid + 1 , endIndex , searchEle);
	  }
	  else{
		 return BinarySearchEle(arr , startIndex , mid - 1 , searchEle);
	  }
	 
           
	  
	  }
	  
          public static void main(String[] args){
           int arr[] = new int[] {12,23,34,45,56,67,78,90};

	   int startIndex = 0;
	   int endIndex = arr.length-1;
	   int searchEle = 78;
	   
	   int index  =  BinarySearchEle(arr,startIndex,endIndex,searchEle);
	   if(index != -1)
		   System.out.println("Element found at index : " + index);
	   else
		   System.out.println("Element not found");

	  }
}

