// In this we will check the first occurence of key and return index
public class firstOccurence {
    public static int checkFirst(int arr[],int key,int i){
        if(i==arr.length){
            return -1;
        }
        if(arr[i]==key){
            return i;
        }

        return checkFirst(arr,key,i+1);
    }
    public static void main(String args[]){
        int arr[]={8,3,6,9,5,10,2,5,3};
        System.out.println(checkFirst(arr,2,0));
    }
    
}
