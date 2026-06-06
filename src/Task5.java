import java.util.Scanner;

public class Task5 {
    public static void main(String[]args) {
Scanner scanner = new Scanner(System.in);

        System.out.print("Enter 1st Number: ");
        int num1 = scanner.nextInt();

        System.out.print("Enter 2nd Number: ");
        int num2 = scanner.nextInt();

        System.out.print("Enter 3rd Number: ");
        int num3 = scanner.nextInt();

        if(num1 == num2 && num1 == num3) {
            System.out.println("All numbers are equal");
        }
        if(num1 > num2 && num1 > num3) {
            System.out.println("1st number is the largest");
        }
        if(num2 > num1 && num2 > num3) {
            System.out.println("2nd number is the largest");
        }
        if(num3 > num1 && num3 > num2) {
            System.out.println("3rd number is the largest");
        }
        if(num1 == num2 && num1 > num3) {
            System.out.println("1st and 2nd number is the largest");
        }
scanner.close();
    }
}