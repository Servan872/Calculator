import java.sql.SQLOutput;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

         Scanner scanner = new Scanner(System.in);
         System.out.println("Kalkulyator proqramina xoş gəldiniz");

        System.out.println("birinci ededi daxil edin");
         double num1 = scanner.nextDouble();
        System.out.println("ikinci ededi daxil edin");
         double num2 = scanner.nextDouble();


        System.out.print("Əməliyyatı daxil edin (+, -, *, /)");
        char operation = scanner.next().charAt(0);

        double result;

        switch (operation) {
            case '+':
                result = num1 + num2;
                break;
            case '-':
                result = num1 - num2;
                break;
            case '*':
                result = num1 * num2;
                break;
            case '/':
                if (num2 == 0) {
                    System.out.println("Sıfıra bölmək olmaz!");
                    return;
                }
                result = num1 / num2;
                break;
            default:
                System.out.println("Yanlış əməliyyat daxil etdiniz!");
                return;
        }

        System.out.println("Nəticə: " + result);
    }


    }
