class BMW{
	int foundationYear = 1909;
	String foundationCountry = "Germany";
	BMW(){
		System.out.println("the ultimate driving machine");
	}
	void dispInfo(){
		System.out.println("foundation Year:"+foundationYear);
	
		System.out.println("foundation Country:"+foundationCountry);
	}
}
	
class Client{
	public static void main(String[] args){
		BMW car = new BMW();
		car.dispInfo();
	}
}
