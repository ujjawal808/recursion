// find all the occurence of a given key
public class pq_1 {
    public static void findOcc(int arr[],int key,int i){
        // Base case
        if(i==arr.length){
            return;
        }
        // Kaam
        if(arr[i]==key){
            System.out.println(i +" ");
            
        }
       findOcc(arr, key, i+1);
    }
    public static void main(String args[]){
        int arr[]={3,2,4,5,6,2,7,2,2};
        int key=2;
        findOcc(arr, key, 0);
    }
    
}
