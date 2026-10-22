package recurison;

import java.util.Scanner;

public class palidromeNumber {
    static boolean  ispalidrome(String s ,int i ,int j ){
        if(i>=j){
            return true ;
        }
        if(s.charAt(i)!=s.charAt(j)){
            return false;
        }
        return ispalidrome(s,i+1,j-1);
    }
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        System.out.println("enter a String");
        String s = sc.nextLine();
        if(ispalidrome(s,0,s.length()-1)){
            System.out.println("plaidrome");
        }else{
            System.out.println("not a palidrome");
        }
    }
}
