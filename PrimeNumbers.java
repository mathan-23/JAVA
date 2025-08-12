import java.util.*;
public class PrimeNumbers {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        for(int i=a;i<b;i++){
            for(int j=2;j<i;j++){
                if(i%j==0){
                    System.out.println(i)
                }
            }
        }        
    }
}
