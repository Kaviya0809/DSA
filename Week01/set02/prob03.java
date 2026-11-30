package Week01.set02;

import java.util.Scanner;

public class prob03 {
    //program to get firstName and lastName and n as input and print fullName that is firstName+lastName for n times.
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        String fname = in.next();
        String lname = in.next();
        int n1 = in.nextInt();
        for(int i=0; i<n1; i++){
            System.out.println(fname + lname);
        }
    }
}
