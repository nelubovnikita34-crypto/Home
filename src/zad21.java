import java.util.Scanner;

public class zad21 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Введите число" );
        int number = sc.nextInt();
        System.out.println(number % 2 == 0 ?"Чет" : "Нечет");
        //идя была чучуть другая но встроеный помощник мне помог я хотел через if сделать
        //но оказыватьес можно проще

    }
}
