//positive or negative number or not
 
import java.util.Scanner;
class positive{
    public static void main(String [] args){

    Scanner sc=new Scanner(System.in);

    System.out.println("enter the number");
    int num=sc.nextInt();
    
   String op=(num > 0)?(num +" it is positive"):
             (num < 0)?(num +" it is negative"):
                       (num +"it is a zero number");
   
   System.out.println(op);
  }
}
