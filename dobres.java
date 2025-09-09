import java.util.Scanner;
class dobres{
 public static void main(String[] Args){
 Scanner input=new Scanner(System.in);
 double a,b,c,res1,res2,res4,res3;
 System.out.println("Enter the three numbers on whom the desired operation is to be performed:");
 a=input.nextInt();
 b=input.nextInt();
 c=input.nextInt();
 res1=a+b*c;
 res2=a*b+c;
 res3=c+a/b;
 res4=a%b+c;
 System.out.println("The results for "+a+" + "+b+" * "+c+"is "+res1+" , "+a+" * "+b+"+ "+c+" is "+res2+","+c+" + "+a+" / "+b+" is "+res3+" , and "+a+" % "+b+" + "+c+" is "+res4+" ");}}