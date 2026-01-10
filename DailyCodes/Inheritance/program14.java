class BMW{
	int foundationYear = 1909;
	String foundationCountry = "Germany";
	BMW(){
		System.out.println("The ultimate driving machin");
	}
	void dispBMW(){
		System.out.println("Foundation year:"+foundationYear);
		System.out.println("foundation Country:"+foundationCountry);
	}
}
class Series7 extends BMW{
	String modelNum = "740d";
	Series7(){
		System.out.println("Luxurious Driving");
	}
	void dispSeries(){
		System.out.println("Model num:"+modelNum);
	}
}
class Client{
	public static void main(String[] args){
		Series7 car = new Series7();
		car.dispBMW();
		car.dispSeries();
	}
}
	
