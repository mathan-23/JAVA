import java.util.Scanner;
import java.lang.*;

public class ReversingWords {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        String[] s = new String[100];
        String word = "";
        for (int i=0;i<str.length(); i++){
            if (str.charAt(i)!=' '){
                word=str.charAt(i);
            }
        }

    }
}
