import java.util.Scanner;
class divsior{
 public static void main(String[] args){
 Scanner input=new Scanner(System.in);
 int num1;
 System.out.println("Enter your number:");
 num1=input.nextInt();
 if(num1%5==0){
 System.out.println("The number is divisible by 5");}
 else{
  System.out.println("The number is not divisible by 5");}}}