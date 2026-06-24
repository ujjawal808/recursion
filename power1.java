public class power1 {
    public static int power(int x,int n){
        // Base condn
        if(n==0){
            return 1;

        }
        int xnm1=power(x,n-1);
        int xn=x*xnm1;
        return xn;
    }
    public static void main(String args[]){
        int x=2;
        System.out.println(power(x,10));

    }
    
}
