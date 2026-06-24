public class factorial {
    public static int Fact(int n){
       
        // Base condn.
        if(n==0){
           return 1;
        }
        else{
          int fnm1=Fact(n-1);//4,3,2,1
          int fac=n * Fact(n-1);//5*4,5*4*3 like this
          return fac;


        }


    }
    public static void main(String args[]){
        int n=5;
       
        System.out.println(Fact(n));

    }
    
}
