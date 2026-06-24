import java.util.*;
public class sunofN_natural {
    public static int sum(int n){
        // Base cond
        if(n==1){
            return 1;
        }
        else{
            int snm1=sum(n-1);// sum of (n-1) numbers
            int s=n+snm1; // add current n 
            return s;
        }

    }
    public static void main(String args[]){
       int n=5;
       System.out.println(sum(n));
        
            
        }
    }
    // Its time and space complexity is o(n).
    

