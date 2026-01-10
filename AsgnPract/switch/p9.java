import java.util.*;
class p9{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		char grade;
		System.out.println("Enter subj1 marks:");
		int sub1 = sc.nextInt();

		System.out.println("Enter subj2 marks:");
		int sub2 = sc.nextInt();

		System.out.println("Enter subj3 marks:");
		int sub3 = sc.nextInt();

		System.out.println("Enter subj4 marks:");
		int sub4 = sc.nextInt();

		System.out.println("Enter subj5 marks:");
		int sub5 = sc.nextInt();
		
		int passMarks = 28;

		if(sub1>=28 && sub2>=28 && sub3>=28 && sub4>=28 && sub5>=28){
			int res = sub1+sub2+sub3+sub4+sub5;
			//float perc = (sub1+sub2+sub3+sub4+sub5)/5
			if(res>300){
				grade = 'A';
			}
			else if(res>200){
				grade = 'B';
			}
			else{
				grade = 'C';
			}
			
			switch(grade){
				case 'A':System.out.println("first class");
					     break;
			        case 'B':System.out.println("second class");
					  break;
                                case 'C':System.out.println("third class");
					 break;

                        }
		}
		else{
			System.out.println("you are fail");
		}
	}
}

				
		
		
		
		
		
