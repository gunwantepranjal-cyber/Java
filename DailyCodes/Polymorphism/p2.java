class Addition{
	void add(int x , int y){
		System.out.println("int-int");
	}
	void add(int x , int y,int z){
		System.out.println("int-int-int");
	}
	void add(int x , float y){
		System.out.println("int-float");
	}
}
class Client{
	public static void main(String[] args){
		Addition obj = new Addition();
		obj.add(10,20);
		obj.add(10,20,30);
		obj.add(10,3.4);//error
	}
}

