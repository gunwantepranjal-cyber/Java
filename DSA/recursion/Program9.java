// binary recursion
class PrintNum{
	static void printnum(int num){
        if(num <= 1 )
           return ;
	 printnum(num-2);
	 System.out.println(num);
	 printnum(num-1);
	}
	public static void main(String[] args){
		printnum(5);

	}
}



