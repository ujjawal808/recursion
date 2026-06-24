//  tiling problem formula are like fibonacci series f[n]=f[n-1]+f[n-2].
public class tilingProblem {
    public static int calTiling(int n){//2*n
        // Base case
        if(n==0 || n==1){//no tiles
            return 1;
        }
        // For vertically
        int fmn1=calTiling(n-1);//vertically one tile is required  2*n.
        // For horizontally 
        int fmn2=calTiling(n-2);//Horizontally two tile required for 2*n.
        int totalValue=fmn1+fmn2;//f[n]
        return  totalValue;

    }
    public static void main(String args[]){
        int n=4;
        System.out.println("total ways are:" + calTiling(n) );

    }
    
}
