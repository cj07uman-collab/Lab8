import java.util.Scanner;

/**
 * Takes an expression in postfix notation as input from a user and outputs the result of the expression.
 *
 * @author (Chris Umano)
 * @version (12/6/2026)
 */
public class PostFixCalculator
{
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        String postFix;
        boolean done = false;
        double value;
        while(!done){
            System.out.println("Enter a postfix expression or DONE to end: ");
            postFix = in.nextLine();
            if(postFix.equalsIgnoreCase("DONE")){
                done = true;
            }
            else{
                Stack<Double> stack = new Stack<Double>();
                String[] expression = postFix.split("\\s+");
                for(String str : expression){
                    if(str.equals("+")){
                        double a = stack.pop();
                        double b = stack.pop();
                        stack.push(b + a);
                    }
                    else if(str.equals("-")){
                        double a = stack.pop();
                        double b = stack.pop();
                        stack.push(b - a);
                    }
                    else if(str.equals("*")){
                        double a = stack.pop();
                        double b = stack.pop();
                        stack.push(b * a);
                    }
                    else if(str.equals("/")){
                        double a = stack.pop();
                        double b = stack.pop();
                        stack.push(b / a);
                    }
                    else {
                        stack.push(Double.parseDouble(str));
                    }
                }
                value = stack.pop();
                System.out.println("The expression " + postFix + "evaluates to " + value);
                System.out.println();
                System.out.println("Press Enter to continue");
            }
        }

    }
}