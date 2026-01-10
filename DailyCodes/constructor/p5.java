class Demo{
	int x = 10;
	static int y = 10;
	static{
		System.out.println("In static block");
	}
	{
		System.out.println("In instance block");
	}
	Demo(){
		System.out.println("In constructor");
	}
	static void run(){
		System.out.println("Staic method");
	}
	void fun(){
		System.out.println("Instance method");
	}
	public static void main(String[] args){
		System.out.println("In main");
		run();
		Demo obj = new Demo();
		obj.fun();
	}
}
