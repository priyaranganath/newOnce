package Backtracting;

public class Subarray {
    public static void subArray(String str,String ans,int i){
        //base case
        if(i==str.length()){
            if(ans.length()==0){
                System.out.println("null");
            }else{
                System.out.println(ans);
            }
            return;
        }

        //recursion

        subArray(str,ans+str.charAt(i),i+1);
        subArray(str,ans,i+1);
    }
    public static void main(String[] args) {
        String str="abc";
        subArray(str,"",0);
    }
}
