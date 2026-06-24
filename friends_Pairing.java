// It is used to  find the no of totalways in we we paired a friends .it can be single or either a pair
public class friends_Pairing {
    public static int  calPair(int n){
        // Base case
        if(n== 1 ||n==2){
           return n;
        }
        // choice either single or pair
        // for single
        int fmn1=calPair(n-1);
        // for pair
        int fmn2=calPair(n-2);
        int ways=(n-1) * fmn2;
        // calculate total ways
        int totWays=fmn1 + ways;
        return  totWays;
    }
    public static void main(String args[]){
        int n=3;
        System.out.println("Total ways are:"+ calPair(n));
    }
    
}
