import java.util.Scanner;

public class gpaconversion{
    public static void main(String[] args){
        Scanner scan = new Scanner(System.in);
        System.out.println("enter your gpa");
        float gpa = scan.nextFloat();
        if(gpa < 0.0 || gpa > 4.0){
            System.out.println("error GPA must be in between 0.0 and 4.0");
            return;
            
        } 
        String grade;
        if(gpa>3.7){
            grade= "A+";
            
        }else if(gpa>3.2){
            grade= "A";
            
        }else if(gpa>3.0){
            grade= "B";
            
        }else if(gpa>2.0){
            grade= "C";
        }else if(gpa>1.0){
            grade= "D";
        }else{
            grade= "Fail";
        }
        System.out.println("your grade is" + gpa);
    }
}