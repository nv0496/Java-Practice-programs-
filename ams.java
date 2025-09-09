import java.util.Scanner;
class ams{
 public static void main(String[] args){
  Scanner input=new Scanner(System.in);
  int rem=0,sumr=0,num,orig;
  System.out.println("Enter the number:");
  orig=input.nextInt();
  num=orig;
  while(num!=0){
   rem=num%10;
   sumr=sumr+(rem*rem*rem);
   num=num/10;}
  if(sumr==num){
   System.out.println("The number is an amstrong number");}
  else{
   System.out.println("The number is not an amstrong number");}}}
  