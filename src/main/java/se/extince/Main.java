package se.extince;
import java.util.Scanner;
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    static void main() {
        int number1 = 0;
        int number2 = 0;
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter first number:");
        number1 = scanner.nextInt();

        System.out.println("Enter first number:");
        number2 = scanner.nextInt();

        System.out.println(number1 + " + " + number2 + "=" +  (int) (number1+number2));
        System.out.println(number1 + " - " + number2 + "=" + (int) (number1-number2));
        System.out.println(number1 + " * " + number2 + "=" + (int) (number1*number2));
        System.out.println(number1 + " / " + number2 + "=" + (float) ((float)number1/(float)number2));





    }
}
