class ArrayDemo{
	public static void main(String[] args){
		int x = 10 ;
		Integer y = 10;
		int z = 10;
		System.out.println(System.identityHashCode(x));
		System.out.println(System.identityHashCode(y));
		System.out.println(System.identityHashCode(z));
	}
}
