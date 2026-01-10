class Parent{
	int x = 10;
	Parent(){
		System.out.println("Parent constructor");
	}
	void dispParent(){
		System.out.println(x);
	}
}
class Child extends Parent{
	Child(){
		System.out.println("Child Constructor");
	}
	void dispChild(){
		System.out.println(x);
	}
}
class Client{
	public static void main(String[] args){
		Child obj = new Child();
		obj.dispParent();
		obj.dispChild();
	}
}
