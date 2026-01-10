import java.io.*;
class Demo{
	public static void main(String[] args)throws IOException{
		InputStreamReader isr = new InputStreamReader(System.in);
		BufferedReader buff = new BufferedReader(isr);

		System.out.println("Enter society name:");
		String soc = buff.readLine();

		System.out.println("Enter wing name:");
		char wing =(char)buff.read();
		buff.skip(1);

		System.out.println("Enter wing name:");
		int wing1 = Integer.parseInt(buff.readLine());

		System.out.println("Enter rent");
		float rent = Float.parseFloat(buff.readLine());	


		System.out.println(soc);
		System.out.println(wing);
		System.out.println(wing1);
		System.out.println(rent);


	}
}

