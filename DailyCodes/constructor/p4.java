class Demo{
	int x = 10;
	{
		System.out.println("Instance block");
	}
	Demo(){
		System.out.println("In constructor");
	}
	void fun(){
		System.out.println("Instance method");
	}
	public static void main(String[] args){
		Demo obj = new Demo();
		obj.fun();
	}
}
