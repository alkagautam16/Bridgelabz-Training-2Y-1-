package String.practice;

public class methodss {
    public static void main(String[]args){
        StringBuilder str = new StringBuilder();
        str.append("Dinesh");
        str.insert(5,"x");
        System.out.println("to add apend method " +str);
        System.out.println("to insert char"+str);
        str.reverse();
        System.out.println("to reverse "+str);
        str.delete(5,5);
        System.out.println(str);
        str.deleteCharAt(5);
        System.out.println(str);
    }
}
