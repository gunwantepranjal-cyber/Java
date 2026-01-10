class SwitchDemo{
	public static void main(String[] args){
		String cmpName = "google";
		switch(cmpName){
			
			case "Apple" -> System.out.println("one");
			case "microsoft" -> System.out.println("two");
			case "amazon" -> System.out.println("three");
			case "google" -> System.out.println("four");
			default -> System.out.println("invalid");
		}
	}
}
