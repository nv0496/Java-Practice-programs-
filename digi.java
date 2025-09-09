import java.util.Scanner;
class digi{
 public static void main(String[] args){
  Scanner input=new Scanner(System.in);
  int sumr=0,num,orignum;
  orignum=num;
  System.out.println("Enter the number:");
  num=input.nextInt();
  while(num!=0){
   sumr=sumr+1;
   num=num/10;}
  System.out.println("The number of digits in the number "+orignum+" is "+sumr+" ");}}