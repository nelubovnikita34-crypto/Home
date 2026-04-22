import java.util.Scanner;

public class zad23 {
    public static void main(String[] args) {
        Scanner a = new Scanner(System.in);
        System.out.println("Введите число");
        int number = a.nextInt();
        if (number < 0) {
            System.out.println("Число отрицательное");
        }
            else if (number > 0) {
                System.out.println("Число положительное");
            }else {
                System.out.println("Число равно 0");
            }

        }

    }