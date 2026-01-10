//String Tokenizer
import java.util.*;
class  StringTokenizerDemo{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter emp name, cmp name and location");
		String info = sc.nextLine();
		StringTokenizer st = new StringTokenizer(info," ");
	        System.out.println("emp name:"+st.nextToken());

	        System.out.println("cmp name:"+st.nextToken());

	        System.out.println("location name:"+st.nextToken());

		
	}
}
