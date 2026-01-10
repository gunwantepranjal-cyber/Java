class div3or7{
	public static void main(String[] args){
		int a = 21;
		if(a%3==0 || a%7==0){
			if(a%3==0){
				System.out.println(a+" a is divisible by 3");
			}
		        else if(a%7==0){
				System.out.println(a+" a is divisible by 7");
			}
			else{
				System.out.println(a+" a is divided by both 3 and 7");
			}
		}
		else{
			System.out.println(a+" is neither divided by 3 not 7");
		}
	}
}
