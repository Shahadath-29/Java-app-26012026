import java.util.Scanner;
class mainProgram1{
	 static  int subjectMarks[];
      	 static int totalMarks;
         int subject1Marks,subjectMarks2,subject3Marks,subject4Marks,subject5Marks;
       static void takeInput(){
	   subjectMarks=new int[5];
           Scanner scanner=new Scanner(System.in);
	   System.out.print("Enter Subject 1 marks:");
           subjectMarks[0]=scanner.nextInt();
	   System.out.print("Enter Subject 2 marks:");
           subjectMarks[1]=scanner.nextInt();
	   System.out.print("Enter Subject 3 marks:");
           subjectMarks[2]=scanner.nextInt();
	   System.out.print("Enter Subject 4 marks:");
           subjectMarks[3]=scanner.nextInt();
	   System.out.print("Enter Subject 5 marks:");
           subjectMarks[4]=scanner.nextInt();


       }
		static void printIndividualMarks(){
		System.out.println("Subject 1 marks:"+subjectMarks[0]);
		System.out.println("Subject 2 marks:"+subjectMarks[1]);
		System.out.println("Subject 3 marks:"+subjectMarks[2]);
       		System.out.println("Subject 4 marks:"+subjectMarks[3]);
       		System.out.println("Subject 5 marks:"+subjectMarks[4]);
	}
	public static void main(String[] args){
		takeInput();
		printIndividualMarks();

       
	}
   
    
}