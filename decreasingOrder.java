public class decreasingOrder {
    public static void decreasing(int n){
        if(n==1){//base condn
            System.out.println(n);
            return;

        }
        else
        {
    
            System.out.println(n+" ");
            decreasing(n-1);

        }

    }
    public static void main(String args[]){
        int n=10;
        decreasing(n);
    }
    
}
