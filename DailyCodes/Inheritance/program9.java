class Parent{
	int x = 10;
	Parent(){
		System.out.println("Parent Constructor");
	}
}
class Child extends Parent{
	int x = 20;
	Child(){
		System.out.println("Child Constructor");
	}
	void dispChild(){
		System.out.println(x);
		System.out.println(super.x);
	}
}
class Client{
	public static void main(String[] args){
		Child obj = new Child();
		obj.dispChild();
		System.out.println(obj);
	}
}


