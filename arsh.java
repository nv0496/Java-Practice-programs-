import java.util.Scanner;
class arsh{
 public static void main(String[] args){
  Scanner input=new Scanner(System.in);
  int ar1[]=new int[10];
  int sum=0,num;
  for(int i=0;i<10;i++){
   System.out.println("Enter the number for the "+(i+1)+" element:");
   num=input.nextInt();
   if(num==0 || num<0){
    break;}
   else{
    ar1[i]=num;}}
  for(int i=0;i<10;i++){
   System.out.println(ar1[i]);
   sum=sum+ar1[i];}
  System.out.println("The sum of all these elements is "+sum+" ");}}
   