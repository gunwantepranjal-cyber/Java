// binary recursion
class PrintNum{
	static int printnum(int num){
        if(num <= 1 )
           return 1;
	 return printnum(num-2) + printnum(num-1);
	}
	public static void main(String[] args){
        int sum = printnum(5);
	System.out.println(sum);

	}
}



