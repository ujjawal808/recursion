//In this we have to print all binary string of size n without consecutive ones

public class binaryString {
    public static void calCons(int n,String sb,int lastDigit){
        if(n==0){
            System.out.println(sb);
            return;
        }
        // Kaam 
        if(lastDigit==0){
            calCons(n-1,sb+"0",0);
            calCons(n-1,sb+"1",1);
        }
        // Now if 1 occur in lastDigit then only 0 will print
        else{
            calCons(n-1,sb+"0",0);
        }
    }
    public static void main(String args[]){
        int n=4;
        int lastDigit=0;
        String sb=new String(" ");
        calCons(n,sb,lastDigit);
        
    }    
}
