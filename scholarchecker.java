import java.util.Scanner;

public class scholarchecker{
    public static void main(String[] args){
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter gpa");
        float gpa = scan.nextFloat();
        System.out.println("Enter attendance");
        int att = scan.nextInt();
        System.out.println("Enter attitude score");
        int ati = scan.nextInt();
        if(gpa > 3.2){
            if(att > 80){
                if(ati < 5){
                    System.out.println("You are eligible for the scholarship");
                }else{
                    System.out.println("You are not eligible for the scholarship");
                }
            }
        }
        
        
    }
}