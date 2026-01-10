 class Bubble{
    static void bubblesort(int arr[]){
	    int count = 0;
        for(int i = 0 ; i < arr.length -1 ; i++){
		boolean flag = false;
		for(int j = 0 ; j < arr.length - i -1 ; j++){
                        if(arr[j] > arr[j+1]){
				int temp = arr[j];
				arr[j] = arr[j+1];
				arr[j+1] = temp;
				flag = true;
			}
		}
	//	System.out.println(++count);
	//	if(flag == false);
	//	break;

	}


   }
   public static void main(String[] args){
     int arr[] = new int[]{23,12,45,90,10,7,8};
     for(int i = 0 ; i  < arr.length ; i++){
	     System.out.println(arr[i]+" ");
     }
     bubblesort(arr);
     System.out.println();
     for(int i = 0 ; i  < arr.length ; i++){
	     System.out.println(arr[i]+" ");
     }
     
    

     
   }


 }
