package Backtracting;

public class Permutations {
    public static void findPerm(String str,String ans){
        //base case
        if(str.length()==0){
            System.out.println(ans);
            return;
        }

        //backtracking
        for(int i=0;i<str.length();i++){
            //"abcde"=ab+de="abde"   char c is removed
            char curr=str.charAt(i);
            String newStr=str.substring(0,i)+str.substring(i+1);
            findPerm(newStr,ans+curr);
        }
    }
    public static void main(String[] args) {
        String str="abc";
        findPerm(str,"");
    }
}
