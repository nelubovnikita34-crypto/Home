import java.util.Scanner;

public class zad25 {
    public static void main(String[] args) {
        Scanner a = new Scanner(System.in);
        System.out.println("Введите число: ");
        int number = a.nextInt();
        if (number % 3 ==0);
        if (number % 5 ==0){
            System.out.println("Всё ок");
        }else {
            System.out.println("не то число");
        }
    }
}
