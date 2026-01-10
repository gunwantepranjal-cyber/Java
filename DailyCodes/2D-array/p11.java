import java.io.*;
class ArrayDemo{
	public static void main(String[] args)throws IOException{
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		System.out.println("Enter rows and columns:");
		int row = Integer.parseInt(br.readLine());
		int col = Integer.parseInt(br.readLine());
		int arr[][] = new int[row][col];
		System.out.println("Enter elements:");
		for(int i = 0 ; i < row ; i++){
			for(int j = 0 ; j < col ; j++){
				arr[i][j] = Integer.parseInt(br.readLine());
			}
		}
		System.out.println("User array:");
                int sum = 0;
		for(int i = 0 ; i < row ; i++){
			for(int j = 0 ; j < col ; j++){
				sum = sum + arr[i][j];
			}
			
		}
			System.out.println("sum is = "+sum);
	}
}

