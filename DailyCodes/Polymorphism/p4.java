class Demo{
	void fun(String x){
		System.out.println("string");
	}
	void fun(StringBuffer x){
		System.out.println("stringBuffer");
	}
}
class Client{
	public static void main(String[] args){
		Demo obj = new Demo();
		obj.fun("fun");
		obj.fun(new StringBuffer("Shashi"));
		obj.fun(new String("Shashi"));
		obj.fun(null);//it match both functions
	}
}

