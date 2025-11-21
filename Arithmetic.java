
/**
 * Write a description of class Arithmetic here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Arithmetic
{
    public static void main(String[] args){
        int a=2;
        int b=3;
        int arithmetic=a+b;
        System.out.println("Arithmetic operators");
        System.out.println("a+b="+(a+b));
        System.out.println("a-b="+(a-b));
        System.out.println("a*b="+(a*b));
        System.out.println("a/b="+(a/b));
        System.out.println("a%b="+(a%b));
        //unary
        System.out.println(a++);
        System.out.println(++a);
        //Assigment 
        System.out.println(a);
        System.out.println(b);
        //Relation operator
        System.out.println("Relation operation");
        System.out.println("a > b: " + (a > b));
        System.out.println("a < b: " + (a < b));
        System.out.println("a == b: " + (a == b));
        System.out.println("a != b: " + (a != b));
        //Logical Operators
      boolean p = true, q = false;
       System.out.println("\nLogical Operators:");
        System.out.println("p && q: " + (p && q));
       System.out.println("p || q: " + (p || q));
       System.out.println("!p: " + (!p));
      //Ternary Operator
     System.out.println("\nTernary Operator:");
     int max = (a > b) ? a : b;
      System.out.println("Max of a and b: " + max);
   }
}