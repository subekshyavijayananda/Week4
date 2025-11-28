import java.util.Scanner;

/**
 * Write a description of class Que11 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Que11
{
    public static void main(String[] args){
        Scanner scan=new Scanner(System.in);
        System.out.println("Enter annual income in NPR");
        double income=scan.nextDouble();
        double tax=0;
        if (income<=500000)
        {
            tax = income * 0.01; 
        } 
        else if (income<=700000)
        {
            tax = 5000+ 0.10 * (income - 500000); 
        }
        else if(income<=1000000)
        {
            tax = 15000+0.20*(income - 700000); 
        }
        else if(income<=2000000){
            tax=35000+0.30*(income-1000000);
        }
        else if(income<=5000000){
            tax=335000+0.36*(income-2000000);
        }
        else{
            tax=1135000+0.39*(income-5000000);
        }
        System.out.println("Total tax is:NPR"+tax);
    }
}