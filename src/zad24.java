import java.util.Scanner;

public class zad24 {
    public static void main(String[] args) {
        Scanner a = new Scanner(System.in);
        System.out.println("Введите число 1:");
        Scanner b = new Scanner(System.in);
        System.out.println("Введите число 2:");
        int number = a.nextInt();
        int number2 = b.nextInt();
        if (number > number2){
            System.out.println(number + " " + ">" + " " + number2 +" " + "число 1 больше числа 2");
        } else {
            System.out.println(number2 + " " + ">" + " " + number + " " + "число 2 больше числа 1");
        }
    }
}
