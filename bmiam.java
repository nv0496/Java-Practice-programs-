import java.util.Scanner;
class bmia{
 public static void main(String[] args){
  Scanner input=new Scanner(System.in);
  int n;
  double bmi;
  System.out.println("Enter the number of entries:");
  n=input.nextInt();
  String [] ar21=new String[n];
  double ar1[]=new double[n];
  double ar2[]=new double[n];
  double ar3[]=new double[n];
  for(int i=0;i<n;i++){
   System.out.println("Enter the weight(in kg):");
   ar1[i]=input.nextDouble();
   System.out.println("Enter the height(in m):");
   ar2[i]=input.nextDouble();
   ar3[i]=ar1[i]/(ar2[i]*ar2[i]);
   bmi=ar3[i];
   if(bmi<=18){
    ar21[i]="Underweight";}
   else if(bmi>18.5 && bmi<24.9){
    ar21[i]="Normal";}
   else if(bmi>25.0 && bmi<39.9){
    ar21[i]="Overweight";}
   else{
    ar21[i]="Obese";}}
  for(int i=0;i<n;i++){
   System.out.println("Weight: "+ar1[i]+" Height: "+ar2[i]+" BMI: "+ar3[i]+" Weight Status: "+ar21[i]+" ");}}}