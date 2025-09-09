import java.util.Scanner;
public class evenCheck{
 public static void main(String[] args){
  Scanner input=new Scanner(System.in);
  int number;
  System.out.println("Enter the number:");
  number=input.nextInt();
  System.out.println("The even numbers upto "+number+" are");
  for(int i=1;i<=number;i++){
   if(i%2==0){
    System.out.println(" "+i+" ");}
   else{
    continue;}}}}