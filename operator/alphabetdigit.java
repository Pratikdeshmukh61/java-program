//alphabet,digit or not 

import java.util.Scanner;
class alphabet
{
   public static void main(String[] args){
    
   Scanner sc=new Scanner(System.in);
   System.out.println("enter the special charcter");
  
   char ch=sc.next().charAt(0);
   
   String op = (ch>=45 && ch<=57)?
        (ch + "is a digit"):
     
     (ch>=65 && ch<=90 || ch>=97 && ch<=122)?
     (ch + "is a special charcter"):
     (ch + "is not a alphabet & digit")

      System.out.println(op);
   }
}
