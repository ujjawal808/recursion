public class pq_3 {
    public static int findLength(String str){
        // Base case-> if there is no element that is null
        if(str.length()==0){
            return 0;
        }
        return findLength(str.substring(1))+1;
    }
    public static void main(String args[]){
        String str="abcde";
        System.out.println(findLength(str));
    }
    
}
