import java.util.Scanner;

public class Calculator {

    // Simple Calculations Method
    public static void simpleCalculator(Scanner sc) {

        double num1, num2, result;
        char operator;

        System.out.println("\n===== SIMPLE CALCULATOR =====");

        System.out.print("Enter first number: ");
        num1 = sc.nextDouble();

        System.out.print("Enter second number: ");
        num2 = sc.nextDouble();

        System.out.println("\nChoose Operation:");
        System.out.println("+  Addition");
        System.out.println("-  Subtraction");
        System.out.println("*  Multiplication");
        System.out.println("/  Division");
        System.out.println("%  Modulus");

        System.out.print("Enter operator: ");
        operator = sc.next().charAt(0);

        switch(operator) {

            case '+':
                result = num1 + num2;
                System.out.println("Result = " + result);
                break;

            case '-':
                result = num1 - num2;
                System.out.println("Result = " + result);
                break;

            case '*':
                result = num1 * num2;
                System.out.println("Result = " + result);
                break;

            case '/':
                if(num2 != 0) {
                    result = num1 / num2;
                    System.out.println("Result = " + result);
                } else {
                    System.out.println("Cannot divide by zero");
                }
                break;

            case '%':
                result = num1 % num2;
                System.out.println("Result = " + result);
                break;

            default:
                System.out.println("Invalid Operator");
        }
    }

    // Scientific Calculations Method
    public static void scientificCalculator(Scanner sc) {

        int choice;
        double num1, num2, result;

        System.out.println("\n===== SCIENTIFIC CALCULATOR =====");

        System.out.println("1. Power");
        System.out.println("2. Square Root");
        System.out.println("3. Square");
        System.out.println("4. Cube");

        System.out.print("Enter your choice: ");
        choice = sc.nextInt();

        switch(choice) {

            case 1:
                System.out.print("Enter base number: ");
                num1 = sc.nextDouble();

                System.out.print("Enter power: ");
                num2 = sc.nextDouble();

                result = Math.pow(num1, num2);

                System.out.println("Result = " + result);
                break;

            case 2:
                System.out.print("Enter number: ");
                num1 = sc.nextDouble();

                result = Math.sqrt(num1);

                System.out.println("Square Root = " + result);
                break;

            case 3:
                System.out.print("Enter number: ");
                num1 = sc.nextDouble();

                result = num1 * num1;

                System.out.println("Square = " + result);
                break;

            case 4:
                System.out.print("Enter number: ");
                num1 = sc.nextDouble();

                result = num1 * num1 * num1;

                System.out.println("Cube = " + result);
                break;

            default:
                System.out.println("Invalid Choice");
        }
    }

    // Unit Conversion Method
    public static void unitConversion(Scanner sc) {

        int choice;
        double value, result;

        System.out.println("\n===== UNIT CONVERSIONS =====");

        System.out.println("1. Celsius to Fahrenheit");
        System.out.println("2. Kilometer to Meter");
        System.out.println("3. Meter to Kilometer");
        System.out.println("4. Rupees to Paise");

        System.out.print("Enter your choice: ");
        choice = sc.nextInt();

        switch(choice) {

            case 1:
                System.out.print("Enter temperature in Celsius: ");
                value = sc.nextDouble();

                result = (value * 9/5) + 32;

                System.out.println("Temperature in Fahrenheit = " + result);
                break;

            case 2:
                System.out.print("Enter kilometers: ");
                value = sc.nextDouble();

                result = value * 1000;

                System.out.println("Meters = " + result);
                break;

            case 3:
                System.out.print("Enter meters: ");
                value = sc.nextDouble();

                result = value / 1000;

                System.out.println("Kilometers = " + result);
                break;

            case 4:
                System.out.print("Enter rupees: ");
                value = sc.nextDouble();

                result = value * 100;

                System.out.println("Paise = " + result);
                break;

            default:
                System.out.println("Invalid Choice");
        }
    }

    // Main Method
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int choice;

        do {

            System.out.println("\n==================================");
            System.out.println("      JAVA CALCULATOR PROJECT");
            System.out.println("==================================");

            System.out.println("1. Simple Calculations");
            System.out.println("2. Scientific Calculations");
            System.out.println("3. Unit Conversions");
            System.out.println("4. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch(choice) {

                case 1:
                    simpleCalculator(sc);
                    break;

                case 2:
                    scientificCalculator(sc);
                    break;

                case 3:
                    unitConversion(sc);
                    break;

                case 4:
                    System.out.println("\nThank You for Using Calculator!");
                    break;

                default:
                    System.out.println("\nInvalid Choice");
            }

        } while(choice != 4);

        sc.close();
    }
}