// factorial
class PrintNum{
	static int printnum(int num){
        if(num == 0 )
           return 1;
	 return num * printnum(--num);
	}
	public static void main(String[] args){
        int sum = printnum(5);
	System.out.println(sum);

	}
}



