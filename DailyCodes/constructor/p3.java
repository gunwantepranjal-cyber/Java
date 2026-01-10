class Demo{
	static int y = 10;
	static{
		System.out.println(y);
		System.out.println("In static block");
	}
	static void run(){
		System.out.println("Static method");
	}
	public static void main(String[] args){
		System.out.println(y);
		System.out.println("In main");
		run();
	}
}
