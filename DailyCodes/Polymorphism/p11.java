//method overriding
class Parent{
	Parent(){
		System.out.println("Parent constructor");
	}
	void career(){
		System.out.println("Engg/doctor");
	}
	void marry(){
		System.out.println("Alia bhatt");
	}
}
class Child extends Parent{
	Child(){
		System.out.println("child constructor");

	}
	void marry(){
		System.out.println("disha patani");
	}
}
class client{
	public static void main(String[] args){
		Parent obj1 = new Parent();
		obj1.career();
		obj1.marry();

		Child obj2 = new Child();
		obj2.career();
		obj2.marry();

		Parent obj3 = new Child();
		obj3.career();
		obj3.marry();
	}
}
