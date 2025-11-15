 import java.util.Scanner;
class demo1{
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int num1 = scan.nextInt();
        int num2 = scan.nextInt();
        String  result = (num1>num2)?"num1 is greater":"num2 is greater";
        int count=0;
        for(int i=num1;i<=num2;i=i+1){
            if (i%3==0 && i%5==0){
         System.out.println(i);
         count=count+1;}
         else{
            
         }
        }
        System.out.println(count);
    }
}