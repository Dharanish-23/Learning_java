// Online Java Compiler
// Use this editor to write, compile and run your Java code online
import java.util.Scanner;
class dem1 {
    public static void main(String args[]) {
        Scanner scan = new Scanner(System.in);
        int salary = scan.nextInt();
        int age = scan.nextInt();
        System.out.println("lww");
        if((salary>=20000) || age<=25)
        {
            int loan_amnt = scan.nextInt();
            if (loan_amnt<=50000){
                System.out.println("You are eligibele");
            }
            else{
                System.out.println("The max loan amnt is 50000");
            }

            
        }
        else {
            System.out.println("you are not eligible");

        }
        
    }
}