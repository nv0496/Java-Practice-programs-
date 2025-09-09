import java.util.Scanner;
class discount{
 public static void main(String[] args){
 double discountPercent,fee,amount;
 Scanner input=new Scanner(System.in);
 System.out.println("Enter the fees");
 fee=input.nextDouble();
 System.out.println("Enter the discount percentage");
 discountPercent=input.nextDouble();
 amount=fee*(discountPercent/100);
 fee=fee-amount;
 System.out.println("The discount amount in INR "+amount+" The fees is INR"+fee+" ");}}
 