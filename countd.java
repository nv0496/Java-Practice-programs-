import java.util.Scanner;
class countd{
 public static void main(String[] args){
 Scanner input=new Scanner(System.in);
 int number;
 System.out.println("Enter the number:");
 number=input.nextInt();
 System.out.println(" "+number+" ");
 if(number==1){
  return;}
 else{
  while(number>=1){
  number=number-1;
  System.out.println(" "+number+" ");}}}}