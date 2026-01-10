// sum of first N natural numbers
class PrintNum{
	static int sum = 0;
	static int printnum(int num){
        if(num == 0 )
           return 0;
	 return num + printnum(--num);
	}
	public static void main(String[] args){
        int sum = printnum(10);
	System.out.println(sum);

	}
}



