import java.util.Scanner;
public class chocs{
 public static int chocso(int m,int n){
  int choc=m/n;
  System.out.println("The number of chocoloates for each student is");
  return choc;}
 public static void main(String[] args){
  Scanner input=new Scanner(System.in);
  int m,n,out;
  System.out.println("Enter the number of chocolates:");
  m=input.nextInt();
  System.out.println("Enter the number of students:");
  n=input.nextInt();
  out=chocso(m,n);}}
  