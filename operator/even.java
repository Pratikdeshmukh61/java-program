//even or odd 

import java.util.Scanner;
class positive{
    public static void main(String [] args){

    Scanner sc=new Scanner(System.in);

    System.out.println("enter the number");
    int num=sc.nextInt();
    
   String op=(num%2==0)?(num +" it is even"):(num +" it is odd");
   
   System.out.println(op);
  }
}
