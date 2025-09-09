import java.util.Scanner;
public class track{
 public static int track(int sides){
  int round=5000/sides;
  System.out.println("The number of rounds the athlete has to cover is");
  return round;} 
 public static void main(String[] args){
  Scanner input=new Scanner(System.in);
  int round,sides,side1,side2,side3;
  System.out.println("Enter the length of the first,second and third side respectively(in m)");
  side1=input.nextInt();
  side2=input.nextInt();
  side3=input.nextInt();
  sides=side1+side2+side3;
  round=track(sides);
  System.out.println(round);}}
  