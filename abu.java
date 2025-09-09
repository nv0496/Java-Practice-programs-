import java.util.Scanner;
class abu{
 public static void main(String[] args){
  int sumr=0,num,div;
  Scanner input=new Scanner(System.in);
  System.out.println("Enter the number:");
  num=input.nextInt();
  for(int i=1;i<=num;i++){
   if(i!=num && num%i==0){
    sumr=sumr+i;}
   else{
    continue;}}
  if(sumr>num){
   System.out.println("It is an abundant number");}
  else{
   System.out.println("It is not an abundant number");}}}
   