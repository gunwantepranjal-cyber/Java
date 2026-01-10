import java.util.*;
class Pattern{
	public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
	System.out.println("Enter rows:");
	int rows = sc.nextInt();
	int num = rows;
	if(rows%2!=0){
        for(int i = 1 ; i <= rows ; i++){
		int ch = 64 + i;
		for(int sp = 1 ; sp <= i-1 ; sp++){
			System.out.print("\t");
		}
		for(int j = 1; j <= rows-i+1 ; j++){
			if(i%2!=0 && j%2!=0 || i%2 == 0 && j%2 == 0){
			  System.out.print((char)ch+"\t");
			}
			else{
				System.out.print(ch+"\t");
			}
			ch++;
		}
		System.out.println();
		
	}
	}
	else{
            for(int i = 1 ; i <= rows ; i++){
		int ch = 64 + i;
		for(int sp = 1 ; sp <= i-1 ; sp++){
			System.out.print("\t");
		}
		for(int j = 1; j <= rows-i+1 ; j++){
			if(i%2!=0 && j%2!=0 || i%2 == 0 && j%2 == 0){
			  System.out.print(ch+"\t");
			}
			else{
				System.out.print((char)ch+"\t");
			}
			ch++;
		}
		System.out.println();
		
	}

	}
  }
}
