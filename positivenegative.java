import java.util.Scanner;

public class positivenegative{
    public static void main(String[] args){
        Scanner scan = new Scanner(System.in);
        int num = scan.nextInt();
        if(num > 0){
            System.out.println("it is positive");
        }else if( num < 0){
            System.out.println("it is negative");
        }else{
            System.out.println("it is zero");
        }
        
    }
}