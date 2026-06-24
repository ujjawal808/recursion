public class IncreasingOrder {
    public static void printValue(int n){
        // Base Case
        if(n==1){
            System.out.println(n);
            return;
        }
        
        
        printValue(n-1);//First we print upto 9 elements then go for n=10;
        System.out.println(n +" ");//Print the value of 10
    
    }
    public static void main(String args[]){
        int n=10;
        printValue(n);
    }
    
}
