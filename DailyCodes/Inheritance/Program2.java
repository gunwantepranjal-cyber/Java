class Company {
	String cmpName = "Microsoft";
	String cmpLoc = "Pune";
	void cmpInfo(){
		System.out.println(cmpName);
		System.out.println(cmpLoc);
	}
}
class Employee extends Company{
	String empName = "Rahul";
	String empLoc = "mumbai";
	void empInfo(){
		System.out.println(empName);
		System.out.println(empLoc);
		System.out.println(cmpName);
		System.out.println(cmpLoc);
	}
}
class Client{
	public static void main(String[] args){
		Employee obj = new Employee();
		obj.empInfo();
		obj.cmpInfo();
	}
}
