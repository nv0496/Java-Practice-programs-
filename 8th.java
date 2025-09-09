import java.util.Scanner;
class converter{
 public static void main(String[] args){
 Scanner input= new Scanner(System.in);
 double km;
 System.out.println("Enter the distance in kilometers:");
 km=input.nextDouble();
 double miles=km/1.6;
 System.out.println("The distance in km is "+km+"and in miles it is "+miles+" ");}}