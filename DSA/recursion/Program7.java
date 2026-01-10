// sum of digits of number
class PrintNum{
	static int sum = 0;
	static int printnum(int num){
        if(num == 0 )
           return 0;
	return num%10 + printnum(num/10);
	}
	public static void main(String[] args){
        int sum = printnum(123);
	System.out.println(sum);

	}
}



