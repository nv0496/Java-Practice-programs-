import java.util.Scanner;
class choc{
 public static void main(String[] args){
 Scanner input=new Scanner(System.in);
 int N,M,T,rem;
 System.out.println("Enter the total number of chocolates:");
 N=input.nextInt();
 System.out.println("Enter the number of children:");
 M=input.nextInt();
 T=N/M;
 rem=N%M;
 System.out.println("Each child gets "+T+" chocolates and the remaining chocolates are "+rem+" ");}}
