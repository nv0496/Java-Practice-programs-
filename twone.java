import java.util.Scanner;
class twone{
 public static void main(String[] args){
  Scanner input=new Scanner(System.in);
  int h=0,num1,num2,prod;
  System.out.println("Enter the dimensions of the 2d array:");
  num1=input.nextInt();
  num2=input.nextInt();
  int ar1[][]=new int[num1][num2];
  prod=num1*num2;
  for(int i=0;i<num1;i++){
   for(int j=0;j<num2;j++){
    System.out.println("Enter the element:");
    ar1[i][j]=input.nextInt();}}
  int ar2[]=new int[prod];
  for(int i=0;i<num1;i++){
   for(int j=0;j<num2;j++){
    ar2[h]=ar1[i][j];
	h=h+1;}}
  for(int i=0;i<prod;i++){
   System.out.println(" "+ar2[i]+" ");}}}