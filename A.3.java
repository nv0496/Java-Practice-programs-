import java.util.Scanner;
class arb{
public static void main(String[] args){
 Scanner input= new Scanner(System.in);
 String name=" ",namey=" ";
 String[][] ar1=new String[3][3];
 for(int i=0;i<3;i++){
   System.out.println("Enter the Name:");
   ar1[i][0]=input.next();
   System.out.println("Enter the age:");
   ar1[i][1]=input.next();
   System.out.println("Enter the height:");
   ar1[i][2]=input.next();}
 int temp,tempy;
 temp=Integer.parseInt(ar1[0][1]);
 tempy=Integer.parseInt(ar1[0][2]);
 name=ar1[0][0];
 namey=ar1[0][0];
 for(int i=0;i<3;i++){
   if(Integer.parseInt(ar1[i][1])<temp){
    temp=Integer.parseInt(ar1[i][1]);
	name=ar1[i][0];}
   else{
	 continue;}}
 for(int i=0;i<3;i++){
  if(Integer.parseInt(ar1[i][2])>tempy){
   tempy=Integer.parseInt(ar1[i][2]);
   namey=ar1[i][0];}
  else{
   continue;}}
 System.out.println("The tallest friend is "+namey+" ");
 System.out.println("The youngest friend is"+name+" ");}}
  
 