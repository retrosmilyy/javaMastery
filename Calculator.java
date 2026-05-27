import java.util.Scanner;

public class Calculator {
    public static void main(String[] args){
        try(Scanner input = new Scanner(System.in)) {

            System.out.println("====SIMPLE CALCULATOR====");

            System.out.println("Enter first number: ");
            double num1 = input.nextDouble();


            System.out.println("Enter second number: ");
            double num2 = input.nextDouble();

            System.out.println("Choose operation: + - * /");
            System.out.print("Enter symbol: ");

            char op = input.next().charAt(0);


            double result;

            if(op == '+') {
                result = num1 + num2;
                System.out.println("Result: " + result);
            }

        }
    }
}