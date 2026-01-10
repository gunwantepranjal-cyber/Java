import java.util.*;
class IdentityDemo{
	public static void main(String[] args){
		IdentityHashMap hm = new IdentityHashMap();
		hm.put(128,"kanha");
		hm.put(new Integer(10),"Ashish");
		hm.put(new Integer(10),"Rahul");
		hm.put(128,"Badhe");
		hm.put(12,"Jaddu");
		System.out.println(hm);
	}
}

/*import java.util.*;
class IdentityDemo{
	public static void main(String[] args){
		IdentityHashMap hm = new IdentityHashMap();
		hm.put("Ashish",40);
		hm.put("jaddu",20);
		hm.put(new String("kanha"),10);
		hm.put(new String("Rahul"),30);
		//hm.put(12,"Jaddu");
		System.out.println(hm);
	}
}*/

