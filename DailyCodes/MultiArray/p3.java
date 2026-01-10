import java.io.*;
class ArrayDemo{
	public static void main(String[] args)throws IOException{
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		System.out.println("Enter rows and columns:");
		int rows = Integer.parseInt(br.readLine());
		int cols = Integer.parseInt(br.readLine());

		int arr[][] = new int[rows][cols];

	}
}
