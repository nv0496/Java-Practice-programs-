import java.util.Scanner;
class bmi{
 public static void main(String[] args){
  Scanner input=new Scanner(System.in);
  double weight,height,bmi;
  System.out.println("Enter the weight(in kg) and the height (in cm)");
  weight=input.nextDouble();
  height=input.nextDouble();
  height=height*0.01;
  bmi=weight/(height*height);
  if(bmi<=18.4){
   System.out.println("You are underweight:");}
  else if(bmi>=18.5 && bmi<=24.9){
   System.out.println("You are Normal");}
  else if(bmi>=25.0 && bmi<=39.9){
   System.out.println("You are overweight");}
  else{
   System.out.println("You are obese");}}}
   
