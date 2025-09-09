import java.util.Scanner;
public class comp{
 public static int compar(int n1,int n2,int n3){
  if(n1>n2 && n1>n3){
   System.out.println("The greatest number is "+n1+" ");
   if(n2<n3){
    System.out.println("The lowest number is "+n2+" ");}
   else{
    System.out.println("The lowest number is "+n3+" ");}}
  else if(n2>n3 && n2>n1){
   System.out.println("The greatest number is "+n2+" ");
   if(n1<n3){
    System.out.println("The lowest number is "+n1+" ");}
   else{
    System.out.println("The lowest number is "+n3+" ");}}
  else{
    System.out.println("The greatest number is "+n3+" ");
	if(n1<n2){
	 System.out.println("The lowest number is "+n1+" ");}
	else{
	 System.out.println("The lowest number is "+n2+" ");}}
  return 0;}
 public static void main(String[] args){
  Scanner input=new Scanner(System.in);
  int out,n1,n2,n3;
  System.out.println("Enter the three number respectively:");
  n1=input.nextInt();
  n2=input.nextInt();
  n3=input.nextInt();
  out=compar(n1,n2,n3);
  System.out.println(out);}}
   
 
  