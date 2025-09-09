import java.util.Scanner;
class ageh{
 public static void main(String[] args){
  Scanner input=new Scanner(System.in);
  int age1,age2,age3,height1,height2,height3;
  System.out.println("Enter the age and height of the first friend respectively:");
  age1=input.nextInt();
  height1=input.nextInt();
  System.out.println("Enter the age and height of the second friend respectively:");
  age2=input.nextInt();
  height2=input.nextInt();
  System.out.println("Enter the age and height of the third friend respectively:");
  age3=input.nextInt();
  height3=input.nextInt();
  if(age1<age2 && age1<age3){
   System.out.println("The youngest is the first friend:");}
  else if(age2<age1 && age2<age3){
   System.out.println("The youngest is the second friend:");}
  else{
   System.out.println("The youngest is the third friend:");}
  if(height1>height2 && height1>height3){
   System.out.println("The tallest is the first friend:");}
  else if(height2>height1 && height2>height3){
   System.out.println("The tallest is the second friend:");}
  else{
   System.out.println("The tallest is the third friend:");}}}
  
  