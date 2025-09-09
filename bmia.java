import java.util.Scanner;
class bmia{
 public static void main(String[] args){
  Scanner input=new Scanner(System.in);
  int n;
  double bmi;
  System.out.println("Enter the number of entries:");
  n=input.nextInt();
  String [] ar2=new String[n];
  double ar1[][]=new double[n][4];
  for(int i=0;i<n;i++){
   System.out.println("Enter the weight(in kg):");
   ar1[i][0]=input.nextDouble();
   System.out.println("Enter the height(in m):");
   ar1[i][1]=input.nextDouble();
   ar1[i][2]=ar1[i][0]/(ar1[i][1]*ar1[i][1]);
   bmi=ar1[i][2];
   if(bmi<=18){
    ar2[i]="Underweight";}
   else if(bmi>18.5 && bmi<24.9){
    ar2[i]="Normal";}
   else if(bmi>25.0 && bmi<39.9){
    ar2[i]="Overweight";}
   else{
    ar2[i]="Obese";}}
  for(int i=0;i<n;i++){
   System.out.println("Weight: "+ar1[i][0]+" Height: "+ar1[i][1]+" BMI: "+ar1[i][2]+" Weight Status: "+ar2[i]+" ");}}}