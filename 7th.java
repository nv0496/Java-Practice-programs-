class volume{
 public static void main(String[] args){
 double r=6378;
 double pi= Math.PI;
 double volume=(4.0/3)*pi*(r*r*r);
 double milvolume=volume*1.6;
 System.out.println("The volume of the earth in km^3 is "+volume+" and in miles^3 it is "+milvolume+" ");}}
 