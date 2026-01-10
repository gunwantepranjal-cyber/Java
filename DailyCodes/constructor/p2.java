class Demo1{
	int x = 10;
	static int y = 10;
	static{
	        static x = 10;
		System.out.println("In staic block");
	}
	{
		System.out.println("In instance block");
	}
	Demo1(){
		System.out.println("in constructor");
	}
	static void run(){
		System.out.println("Static method");
	}
	void fun(){
		System.out.println("Instance method");
	}
	public static void main(String[] args){
		System.out.println("In main");
		run();
	}
}
