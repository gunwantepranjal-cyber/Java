class IntegerCache { 
	public static void main(String[] args){
		int x = 225;
		Integer y = 225;
		if(x == y){
			System.out.println("equals");
		}
		else{
			System.out.println("not equals");
		}
		System.out.println(System.identityHashCode(x));

		System.out.println(System.identityHashCode(y));
	}
}


