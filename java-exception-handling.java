import java.io.*;
import java.util.*;

public class Solution {

    static void power(int n,int p) throws Exception
        {
            long ans;
        
            if(n == 0 && p == 0)
            {
                throw new Exception("n and p should not be zero.");    
            }else if(n < 0 || p < 0)
            {
                throw new Exception("n or p should not be negative.");   
            }else{
               ans = (long) Math.pow(n, p);
               System.out.println(ans);
            }
            
           
        }
    public static void main(String[] args) {
        /* Enter your code here. Read input from STDIN. Print output to STDOUT. Your class should be named Solution. */
        Scanner scan = new Scanner(System.in);
        while(scan.hasNextInt())
        {
            int n = scan.nextInt();
            int p = scan.nextInt();
            try{
                power(n, p);
            }catch(Exception e)
            {
                System.out.println(e);
            }
        }
    }
}
