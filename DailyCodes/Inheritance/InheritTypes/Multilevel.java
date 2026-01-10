class Parent{
	Parent(){
		System.out.println("In Parent Constructor");
	}
}
class child extends Parent{
	child(){
		System.out.println("in child constructor");
	}
}
class Child1 extends child{
	Child1(){
		System.out.println("in child1 constructor");
	}
}
class client{
	public static void main(String[] args){
		Child1 obj = new Child1();
	}
}
