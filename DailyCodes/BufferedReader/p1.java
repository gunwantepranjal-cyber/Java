import java.io.*;
class Demo{
	public static void main(String[] args)throws IOException{
		InputStreamReader isr = new InputStreamReader(System.in);
		BufferedReader buff = new BufferedReader(isr);

		System.out.println("Enter num1:");
		int a =Integer.parseInt(buff.readLine());

		System.out.println("Enter num2:");
		int b = Integer.parseInt(buff.readLine());

		System.out.println(a+b);

	}
}

