//positive or negative number
 
import java.util.Scanner;
class positive{
    public static void main(String [] args){

    Scanner sc=new Scanner(System.in);

    System.out.println("enter the number");
    int num=sc.nextInt();
    
   String op=(num > 0)?(num +" it is positive"):(num +" it is negative");
   
   System.out.println(op);
  }
}
