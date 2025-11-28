import java.util.Scanner;

public class evenodd{
 public static void main(String[] args){
     Scanner scan = new Scanner(System.in);
     System.out.println("write a number");
     int num = scan.nextInt();
     if(num %2 == 0){
         System.out.println("it is even");
     }else{
         System.out.println("it is odd");
     }
 }

}