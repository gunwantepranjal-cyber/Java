class StringDemo{
	public static void main(String[] args){
		String str1 = "kanha";
	//	String str2 = new String("kanha");
		String str3 = "Ashish";
      //        String str4 = new String("Ashish");
		String str5 = "kanhaAshish";
                String str6 = str1.concat(str3);
		System.out.println(str5==str6);
		str6 = str6 . intern();
		System.out.println(str5 == str6);
/*System.out.println(System.identityHashCode(str1));
		System.out.println(System.identityHashCode(str3));
		System.out.println(System.identityHashCode(str5));
		System.out.println(System.identityHashCode(str6));*/

	}
}
