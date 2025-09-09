import java.util.Scanner;
class arv{
 public static void main(String[] args){
  Scanner input=new Scanner(System.in);
  int ar1[]=new int[10];
  for(int i=0;i<10;i++){
   System.out.println("Enter the age of the student:");
  ar1[i]=input.nextInt();}
  for(int i=0;i<10;i++){
   if(ar1[i]<0){
    System.out.println("Invalid Entry");}
   else{
    if(ar1[i]>18){
	 System.out.println("Student with the age "+ar1[i]+" is eligible for voting");}
	else{
     System.out.println("Student with the age "+ar1[i]+" is Not eligible for voting");}}}}}
  