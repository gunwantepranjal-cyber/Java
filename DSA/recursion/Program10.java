
class PrintNum{
	
	static int printnum(int num){
        if(num <= 0 )
           return 1;
	int ans1 = num + printnum(num-1);
	System.out.println(ans1);
	int ans2 = num + printnum(num-2);
	System.out.println(ans2);
	 return ans1 + ans2;
	}
	public static void main(String[] args){
         int sum = printnum(2);
	 System.out.println(sum);
	

	}
}



