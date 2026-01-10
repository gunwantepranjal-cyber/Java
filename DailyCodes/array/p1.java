class IntegerCache {
	public static void main(String[] args){
		Integer x = 128;
		Integer y = 128;
		if(x == y){
			System.out.println("equals");
		}
		else{
			System.out.println("not equal");
		}
		System.out.println(System.identityHashCode(x));
		System.out.println(System.identityHashCode(y));
	}
}

