import java.util.Scanner;
public class bank{
 float balance,amount,deposit,withdraw;
 Scanner input=new Scanner(System.in);
 public void getBalance(){
  System.out.println("Enter the balance:");
  balance=input.nextFloat();}
 public void withdraw(){
  System.out.println("Enter the amount to be withdrawn:");
  withdraw=input.nextFloat();
  if(withdraw>balance){
   System.out.println("Insufficient balance");}
  else{
   balance=balance-withdraw;
   System.out.println("Withdrawn Succesfully");}}
 public void deposit(){
  System.out.println("Enter the amount to be deposited:");
  deposit=input.nextFloat();
  balance=balance+deposit;
  System.out.println("Deposited amount succesfully");}
 public void getBal(){
  System.out.println("The balance is"+balance+" ");} 
public static void main(String[] args){
 bank b1=new bank();
 b1.getBalance();
 b1.withdraw();
 b1.deposit();
 b1.getBal();}}