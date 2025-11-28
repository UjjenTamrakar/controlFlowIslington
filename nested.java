import java.util.Scanner;

public class nested{
    public static void main(String[] args){
        Scanner scan = new Scanner(System.in);
        int num = scan.nextInt();
        
        if(num %3==0){
            if(num %5==0){
                System.out.println(num +"it is divisible by both 3 & 5");
            }else{
                System.out.println(num + " it is not divisible by both 3 & 5");
            }
            }else{ System.out.println(num + " it is not divisible by both 3 & 5");
                
            }
        }
            
    }
