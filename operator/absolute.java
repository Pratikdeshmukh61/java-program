import java.util.Scanner;
class absolute{
   public static void main(String[] args){
     

    Scanner sc = new Scanner(System.in);
    
    System.out.println("enter the number");
    int num=sc.nextInt();
    
     int op=(num<0)?(-num):num;

     System.out.println(op);
  }
}
  