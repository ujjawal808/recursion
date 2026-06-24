public class removeDuplicates {
    public static void removeDup(String str,int idx,StringBuilder newStr,boolean map[]){
        // Base case
        if(idx==str.length()){
            System.out.println(newStr);
            return;
        }
        char currChar=str.charAt(idx);
        // Duplicate
        if(map[currChar-'a']==true){
            // map[currChar-'a'] is the index of currChar
            removeDup(str,idx+1,newStr,map);
        }
        else{
            map[currChar-'a']=true;
            removeDup(str,idx+1,newStr.append(currChar),map);
        }

    }
    public static void main(String args[]){
    String str="ApnaCollege".toLowerCase();
    StringBuilder newStr=new StringBuilder(" ");
    boolean map[]=new boolean[26];
    removeDup(str,0,newStr,map);
    }
    
}
