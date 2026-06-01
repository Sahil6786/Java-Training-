import java.util.*;

class Hello 
{
    public static void main(String[] args)
    {

        //Arithmetic operations
        System.out.println("HW");
        int x=10,y=5;
        int sum = x+y;
        int diff = x-y;
        float div = x/y;
        int mod = x%y;
        System.out.println("sum= "+sum + ", diff= " + diff + ", div= " + div + ", mod= " + mod);
       
       //Scanner Class
       Scanner sc = new Scanner(System.in);

       System.out.println("Enter your name=");
       String name = sc.nextLine();
       System.out.println("Enter your age=");
       int age = sc.nextInt();

        //Conditional Statements (Voter eligibilty)
       if(age<18)
       {
        System.out.println("Voter is not eligible.");
        System.out.println("Name : " + name + " " + "Age : " + age);
       }

       else
       {
        System.out.println("Voter is eligible.");
        System.out.println("Name : " + name + " " + "Age : " + age);
       } 

       
       //Basic Calculator
       int a,b,ch;
       System.out.println("Enter 1st number for Calculation :");
       a = sc.nextInt();
       System.out.println("Enter 2nd number for Calculation :");
       b = sc.nextInt();
        //Choice menu
       System.out.println("Choose a number from the menu to perform the given calculation:");
       System.out.println("1. Addition");
       System.out.println("2. Subtraction");
       System.out.println("3. Division ");
       System.out.println("4. Multiplication");
       
       System.out.println("Enter Choice : ");
       ch = sc.nextInt();
        //Calculator Logic
       if(ch==1)
       {
        int add = a+b;
        System.out.println("Sum is : " + add);
       }
       else if(ch==2)
       {
        int sub = a-b;
        System.out.println("Subtraction is : " + sub);
       }
       else if(ch==3)
       {
        float divi = a/b;
        System.out.println("Division is : " + divi);
       }
       else if(ch==4)
       {
        int mul = a*b;
        System.out.println("Multiplication is : " + mul);
       }
    }
}