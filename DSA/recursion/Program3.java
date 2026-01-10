class PrintNum{
	static void printnum(int num){
        if(num == 0)
           return 1;

         return 5 + printnum(--num);
	}
	public static void main(String[] args){
        printnum(3);

	}
}


// output => 16
