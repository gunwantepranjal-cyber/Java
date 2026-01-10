class Company{
	String cmpName = "Microsoft";
	double cmpSal = 2.5;
	void cmpInfo(){
		System.out.println(cmpName);
		System.out.println(cmpSal);
	}
}
class Client{
	public static void main(String[] args){
		//Company.cmpInfo(); ->error

		Company obj = new Company();
			obj.cmpInfo();
	}
}
