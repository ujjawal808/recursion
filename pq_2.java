public class pq_2 {
    public static String  map[]={"zero","one","two","three","four","five","six","seven","eight","nine"};
    public static void findValue(int n){
        // Base case
        if(n==0){
            return;
        }
        // Kaam
        int lastDigit=n % 10;
        findValue(n/10);
        System.out.print(map[lastDigit]+ " ");
        
    }
    public static void main(String args[]){
        int n=1947;
        findValue(n);
    }
    
}
