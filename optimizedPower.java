// In optimized power we simply half the power in two case 1.)if even then simply half the pow int halfPow=optimisedPow(x, n/2) * optimisedPow(x, n/2);and 2.)if odd then halfPow=x*halfPow;
public class optimizedPower {
    public static int optimisedPow(int x,int n){
        // Base condn.
        if(n==0){
            return 1;
        }
        // for even 
        // int halfPow=optimisedPow(x, n/2) * optimisedPow(x, n/2);
        int halfPow=optimisedPow(x, n/2);
        int halfPowSq=halfPow * halfPow;
        // for odd
        if(n %2 !=0){
            halfPowSq=x*halfPowSq;
        }
        return halfPowSq;
    }
    public static void main(String args[]){
        int x=2;
        System.out.println(optimisedPow(x,5));
    }
    
}
