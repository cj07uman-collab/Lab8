import java.util.Scanner;

/**
 * Takes a number from 0 to the max Integer allowed by java and converts it to binary.
 *
 * @author (Chris Umano)
 * @version (12/1/2026)
 */
public class ConvertToBinary
{
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        String numIn;
        int num;
        boolean done = false;
        String binary;
        while(done == false){
            System.out.print("Enter an Integer in [0, " + Integer.MAX_VALUE + "] or done to end: ");
            numIn = in.next(); 
            if(numIn.equalsIgnoreCase("done")){
                done = true;
            }
            else{
                num = Integer.parseInt(numIn);
                binary = Integer.toBinaryString(num);
                System.out.println("The equivalent binary number is: " + binary);
            }
        }

    }
}