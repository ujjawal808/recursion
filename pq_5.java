public class pq_5 {
    public static void towerofHanoi(int n,String src,String help,String dest){
        // Base cond_> move directly from source to destination
        if(n==1){
            System.out.println(" transfer disk " + n + " from " + src + " to " + dest );
            return;
        } 
        // Kaam--------
        // 1. move n-1 disk from souce to helper as destination
        towerofHanoi(n-1,src,dest,help);
        System.out.println(" transfer disk " + n + " from " + src + " to " + dest);
        //3.now,move n-1 disk from helper[source]to destination using source as helper.
        towerofHanoi(n-1, help,src, dest);  

    }
    public static void main(String args[]){
        int n=3;
         int totalSteps = (int) Math.pow(2, n) - 1;
        System.out.println("Total steps required: " + totalSteps);
        towerofHanoi(n,"A","B","C");
    }
    
}
