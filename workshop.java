
/**
 * Write a description of class wrokshop here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class workshop
{
    int age; //instance variable
    static int qty;// static variable
    
    public static void main (String [] args)
    {
        // <className> <variable>=new <classname>();
        int age=18;// local variable
        
        workshop V1= new workshop();// calling instane variable in static methos
        System.out.println(V1.age);
        
        System.out.println(age);
        System.out.println(workshop.qty);
        
        System.out.println("Third week of programming");
    }
}