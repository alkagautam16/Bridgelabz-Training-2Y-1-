package String.practice;

public class withoutsoringSecond {
    public static void main(String[]args){
        int arr[]= {457,8753,97654,97643};
        int la= Integer.MIN_VALUE;
        int  se = Integer.MIN_VALUE;
        for(int i = 0;i<arr.length;i++){
            if(arr[i]>la){
                se = la;
                la=arr[i];
            }else if (arr[i]>se&&arr[i]!=la){
                se = arr[i];
            }
        }
        System.out.println("second largest :"+se);
    }
}
