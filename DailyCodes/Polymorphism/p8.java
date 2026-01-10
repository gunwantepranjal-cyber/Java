class Demo{
	void fun(String x){
		System.out.println("string");
	}
	void fun(StringBuffer sb){
		System.out.println("String buffer");
	}
}
class client{
	public static void main(String[] args){
		Demo obj = new Demo();
		obj.fun("shashi");
		//obj.fun(new Object()); error
		//obj.fun(null); error
	}
}
