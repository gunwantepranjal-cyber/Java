class Demo{
	Demo(){
		System.out.println("No-args constructor");
	}
	Demo(int x){
		this();
		System.out.println("Parameterized constructor");
	}
	public static void main(String[] args){
		Demo obj = new Demo(10);
	}
}
