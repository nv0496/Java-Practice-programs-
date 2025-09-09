import java.util.Scanner;
class bonu{
 public static void main(String[] args){
  Scanner input=new Scanner(System.in);
  double ar1[][]=new double[10][2],ar2[][]=new double[10][2],ar3[][]=new double [10][2];
  double count=0,salary,exp;
  int i=0;
  double bonu,bonua;
  while(count<10){
   System.out.println("\nEnter the salary:");
   salary=input.nextDouble();
   System.out.println("\nEnter the years of experience:");
   exp=input.nextDouble();
   if(exp>0 && salary>0){
    ar1[i][0]=salary;
    ar1[i][1]=exp;
	count=count+1;
	i=i+1;}
   else{
    System.out.println("\nInvalid Entry, Enter again:");}}   
  for(i=0;i<10;i++){
   if(ar1[i][1]>5){
    bonu=ar1[i][0]+(ar1[i][0]*0.05);
	bonua=ar1[i][0]*0.05;
    ar3[i][0]=bonu;
    ar3[i][1]=bonua;}
   else{
    bonu=ar1[i][0]+(ar1[i][0]*0.02);
	bonua=ar1[i][0]*0.02;
	ar3[i][0]=bonu;
	ar3[i][1]=bonua;}}
  for(i=0;i<10;i++){
   System.out.println("\nOld Salary:"+ar1[i][0]+" ");
   System.out.println("\nNew Salary:"+ar3[i][0]+" ");
   System.out.println("\nBonus amount:"+ar3[i][1]+" ");}}}
  