class Core2Web{
	public static void main(String p[]){
		for(int i = 1; i <= 15 ; i++){
			if(i%12==0 || i%4 == 0 && i%3 == 0){
				System.out.println(i);
			}
		}
	}
}
