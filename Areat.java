import java.util.Scanner;
class area{
 public static void main(String[] args){
 Scanner input=new Scanner(System.in);
 double base,height,areacm,areainch,areafeet;
 System.out.println("Enter the base of the triangle:");
 base=input.nextDouble();
 System.out.println("Enter the height of the triangle:");
 height=input.nextDouble();
 areacm=(base*height)*1/2;
 areainch=(base/2.54)*(height/2.54)*1/2;
 areafeet=(base/12)*(height/12)*1/2;
 System.out.println("The height in cm is"+areacm+"and the height in inches is"+areainch+"and the height in feet is"+areafeet+" ");}}
 
 