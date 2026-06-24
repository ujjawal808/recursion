public class sortedArray {
    public static boolean sorted(int arr[],int i){
        // Base condition
        if(i==arr.length-1){
            return true;
        }
        // First check starting two elements
        if(arr[i]>=arr[i+1]){//is current value is greater then next so it means it is not sorted 
            return false;
        }
        // Check after the starting  2 elements 
        return sorted(arr,i+1);
    }
    public static void main(String args[]){
        int arr[]={1,2,3,4,5};
       System.out.println(sorted(arr,0));
    }
    
}
