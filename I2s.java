import java.io.*;
import java.util.*;

public class I2s {

    public static void main(String[] args) {
        /* Enter your code here. Read input from STDIN. Print output to STDOUT. Your class should be named Solution. */
        Scanner scan = new Scanner(System.in);
        
        int n = scan.nextInt();
        String str = new String() ;
        str = str.valueOf(n);
        if(Integer.toString(n).equals(str))
        {
            System.out.println("Good job");
        }else{
            System.out.println("Wrong answer");
        }
        // System.out.println(str);
        
        
    }
}
