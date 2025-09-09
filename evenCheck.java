import java.util.Scanner;
public class evenCheck{
 public static void main(String[] args){
  Scanner input=new Scanner(System.in);
  int number;
  number=input.nextInt();
  for(int i=0;i<=number;i++){
   if(i%2==0){
    System.out.println(" "+i+" ");}
   else{
    continue;}}}}