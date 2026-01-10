class Parent1{
	private int x = 10;
	Parent1(){
		System.out.println("in parent constructor");
	}
	void dispParent(){
		System.out.println(x);
	}
}
class Child extends Parent1{
	Child(){
		System.out.println("in child constructor");
	}
	void dispChild(){
		System.out.println(x);
	}

}
class Client{
	public static void main(String[] args){
		Child obj = new Child();
		obj.dispChild();
	}
}
