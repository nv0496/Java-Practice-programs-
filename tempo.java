import java.util.Scanner;
class tempo{
 public static void main(String[] args){
 double cel,faren;
 Scanner input=new Scanner(System.in);
 System.out.println("Enter the temperature in celcius:");
 cel=input.nextDouble();
 faren=(cel*9/5)+32;
 System.out.println("The temperature in celcius is "+cel+"and in farenheit is "+faren+" ");}}