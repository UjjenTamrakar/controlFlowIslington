import java.util.Scanner;

public class passorfail{
    
    public static void main(String[] args){
    Scanner scan = new Scanner(System.in);
    System.out.println("write your marks");
    
    int marks= scan.nextInt();
    
    if(marks <= 40){
        System.out.println("you are failed");
    }else{
        System.out.println("you are passed");
    }
    
    
    
    }
}