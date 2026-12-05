package Week03.mathConcepts;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class NumberOfDivisors {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        ArrayList<Integer> ans = new ArrayList<>();
        for(int i=1; i*i<=n;i++){
            if(n%i==0){
                ans.add(i);
                if (i != n / i) {
                    ans.add(n / i);
                }
            }
        }
        Collections.sort(ans);
        System.out.println(ans);
    }
}
