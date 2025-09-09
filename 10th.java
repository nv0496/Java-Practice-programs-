import java.util.Scanner;
class height{
 public static void main(String[] args){
 double height,heightfeet,heightinch;
 Scanner input=new Scanner(System.in);
 System.out.println("Enter your height in cm");
 height=input.nextDouble();
 heightinch=height/2.54;
 heightfeet=height/(2.54*12.0);
 System.out.println("The height in cm is "+height+" and in feet is "+heightfeet+" height in inches is "+heightinch+" ");}}