package recurison;

public class EuclideaAlogrithum {
   static int gcd(int a ,int b){
        if(b==0){
            return 0;
        }

        return  gcd(b, a % b);
    }
    public static void main (String[]args){

    }
}
