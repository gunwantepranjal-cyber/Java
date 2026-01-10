// Print numbers in reverse order
class PrintNum{
	static void printnum(int num){
        if(num == 0 )
           return;
	System.out.println(num);
	printnum(--num);
	}
	public static void main(String[] args){
        printnum(5);

	}
}



