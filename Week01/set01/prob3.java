package Week01.set01;

import java.util.Scanner;

public class prob3 {
    //Given mark of student, Print the Grade
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int marks = in.nextInt();
        if(marks>=90){
            System.out.println("Grade A");
        }else if(marks>=80){
            System.out.println("Grade B");
        }else if(marks>=60){
            System.out.println("Grade C");
        }else if(marks>=35){
            System.out.println("Grade D");
        }else{
            System.out.println("Fail");
        }
    }
}
