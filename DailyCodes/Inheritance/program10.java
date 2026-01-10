class Parent{
	int x = 10;
	Parent(){
		System.out.println("Parent constructor");
	}
	void dispParent(){
		System.out.println(x);
		System.out.printn(this); //cannot print super directly 
	}
}
class Child extends Parent{
	int x = 20;
	Child(){
		System.out.println("child constructor");
	}
	void dispChild(){
		System.out.println(x);
		System.out.printn(super.x);

	}
}
class Client{
	public static void main(String[] args){
		Child obj = new Child();
		obj.dispChild();
		System.out.println(obj);
	}
}

