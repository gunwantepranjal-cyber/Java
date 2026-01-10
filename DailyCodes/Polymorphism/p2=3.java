class Demo{
	void fun(int x){
		System.out.println("int");
	}
	void fun(float x){
		System.out.println("flaot");
	}
}
class Client{
	public static void main(String[] args){
		Demo obj = new Demo();
		obj.fun(10);
		obj.fun(23.9f);
		obj.fun('a');
		obj.fun(10.4); // eror
		obj.fun(103);
	}
}
