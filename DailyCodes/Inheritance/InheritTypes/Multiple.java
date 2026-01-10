class Parent{
	Parent(){
		System.out.println("In parent 1 - constructor");
	}
}
class Parent2{
	Parent2(){
		System.out.println("in parent 2 - constructor");
	}
}
class Child extends Parent1,Parent2{
	Child(){
		System.out.println("in child constructor");
	}
}
class client{
	public static void main(String[] args){
		Child obj = new Child();
	}
}
