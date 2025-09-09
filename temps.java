import java.util.Scanner;
class temps{
 public static void main(String[] args){
 Scanner input=new Scanner(System.in);
 double faren,cel;
 System.out.println("Enter the temperature in farenheit:");
 faren=input.nextDouble();
 cel=faren-32.0*(5.0/9.0);
 System.out.println("The temperature in farenheit is "+faren+" and in celcius is "+cel+" ");}}