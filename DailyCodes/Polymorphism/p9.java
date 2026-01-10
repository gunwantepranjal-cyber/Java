class Parent{
	Parent(){
		System.out.println("Parent constructor");
	}
	void fun(){
		System.out.println("Parent fun");
	}
}
class Child extends Parent{
	Child(){
		System.out.println("Child constructor");
	}
	void fun(){
		System.out.println("child fun");
	}
}
class Client{
	public static void main(String[] args){
	Parent obj1 = new Parent();
	Child obj2 = new Child();
	obj1.fun();
	obj2.fun();
	}
}
