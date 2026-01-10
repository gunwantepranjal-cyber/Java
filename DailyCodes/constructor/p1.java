class Demo{
	int x = 10;
	static int y = 10;
	static {
		System.out.println("In static block");
	}
	{
		System.out.println("In instance block");
	}
	Demo(){
		
		System.out.println("In constructor");
	}
	static void run(){
		System.out.println("Static method");
	}
	void fun(){
		System.out.println("Instance method");
	}
	public static void main(String[] args){
		Demo obj = new Demo();
		obj.fun();
		run();
	}
}
