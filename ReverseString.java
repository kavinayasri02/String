import java.util.*;
public class ReverseString {
    public static void main(String[] args) {
        Scanner kavi = new Scanner(System.in);
        String s = kavi.nextLine();
        String rev = "";
        for(int i =s.length()-1;i>=0;i--){
            rev = rev + s.charAt(i);
        }
        System.out.print("Reversed string : " + rev);
    }
}
output : kavinayasri 
    Reversed string : irsayanivak
