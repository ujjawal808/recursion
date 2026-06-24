public class pq_4 {
    public static int calSubstring(String str,int i,int j,int n){
        // Base case
        if(n==1){
            return 1;
        }
        if(n<=0){
            return 0;
        }
        // Base case
        int res=calSubstring(str,i+1,j,n-1)+calSubstring(str,i,j-1,n-1)-calSubstring(str,i+1,j-1,n-2);
        if(str.charAt(i)==str.charAt(j)){
         res++;
        }
        return res;
    }
    public static void main(String args[]){
        String str="aba";
        int n=str.length();
        System.out.println(calSubstring(str,0,n-1,n));
    }
    
}
