class Parent{
	void fun(){
		System.out.println("Parent fun");
	}
}
class Child extends Parent{
	void fun(){
		System.out.println("child fun");
	}
	void run(){
		System.out.println("child - run");
	}
}
class client{
	public static void main(String[] args){
		Parent obj = new Child();
		obj.fun();
		obj.run();
	}
}
