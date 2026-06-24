//    Here look forward and then compare with self
public class lastOccurence {
    public static int lastOcc(int arr[],int key,int i){
        // Base cond.
        if(i==arr.length){
            return -1;
        }
       //    Here look forward and  Recursive call to check the rest of the array
       int isFound=lastOcc(arr,key,i+1);
       //  then compare with self and  If foundIndex is -1 and current element matches, return current index
       if(isFound==-1 && arr[i]==key){//it means it occur only one time so it is first and last
        return i;
       }
    //    if(isFound!=-1){
    //     return isFound;
    //    }
    //    if(arr[i]==key){
    //     return i;
    //    }
    // Otherwise, return whatever was found deeper in recursion
       return isFound;
       
    }
    public static void main(String args[]){
        int arr[]={8,3,6,9,5,10,2,5,3};
       
        System.out.println(lastOcc(arr,5,0));
    }
    
}
