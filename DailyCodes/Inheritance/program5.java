class Parent{
	Parent(){
		super();
		System.out.println("Parent constructor");
	}
}
class Child extends Parent{
	Child(){
		System.out.println("child constructor");
	}
}
class Client{
	public static void main(String[] args){
		Parent p = new Parent();
		Child ch = new Child();
	}
}
