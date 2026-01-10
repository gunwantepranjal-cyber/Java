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
	int x = 20;
	Child(){
		System.out.println("chid constructor");
	}
	void dispChild(){
		System.out.println(x);
		System.out.println(super.x);
	}
}
class Client{
	public static void main(String[] args){
		Parent pobj = new Parent();
		pobj.dispParent();
		Child cobj = new Child();
		cobj.dispChild();
	}
}
