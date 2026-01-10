class Demo{
	void fun(double x){
		System.out.println("double");
	}
	void fun(double ...x){
		
		System.out.println("var-args");
	}
}
class Client{
	public static void main(String[] args){
		Demo obj = new Demo();
		obj.fun(34.5);
		obj.fun(34);
		obj.fun('a');
		obj.fun(34,55,56);
	}
}
