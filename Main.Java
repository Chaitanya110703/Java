import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Calculator calc = new Calculator();

        System.out.println("=== Simple Calculator ===");

        System.out.print("Enter first number: ");
        int a = sc.nextInt();

        System.out.print("Enter second number: ");
        int b = sc.nextInt();

        System.out.println("Select Operation:");
        System.out.println("1. Add");
        System.out.println("2. Subtract");
        System.out.println("3. Multiply");
        System.out.println("4. Divide");
        System.out.print("Choice: ");

        int choice = sc.nextInt();

        switch (choice) {
            case 1:
                System.out.println("Result = " + calc.add(a, b));
                break;
            case 2:
                System.out.println("Result = " + calc.subtract(a, b));
                break;
            case 3:
                System.out.println("Result = " + calc.multiply(a, b));
                break;
            case 4:
                System.out.println("Result = " + calc.divide(a, b));
                break;
            default:
                System.out.println("Invalid Choice!");
        }

        sc.close();
    }
}
