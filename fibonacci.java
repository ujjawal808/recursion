public class fibonacci {
    public static int calFib(int n){
        // Base case
        if(n==0 || n==1){
            return n;
        }
        int fnm1=calFib(n-1);
        int fnm2=calFib(n-2);
        int fn=fnm1+fnm2;
        return fn;
       
    }
    public static void main(String args[]){
        int n=5;
        System.out.println(calFib(n));
    }
    
}
