
class PrintNum{
	static int sum = 0;
	static int printnum(int num){
        if(num == 6 )
           return 0;
	if(num%2 == 0)
		sum = sum + num;
        printnum(++num);
	return sum;
	}
	public static void main(String[] args){
        int sum = printnum(1);
	System.out.println(sum);

	}
}



