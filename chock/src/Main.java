import java.util.Scanner;

public  class   Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);


        System.out.print("Введите количество денег: ");
        int money = scanner.nextInt();

        System.out.print("Введите цену за шоколадку: ");
        int price = scanner.nextInt();

        System.out.print("Введите количество обёрток для обмена: ");
        int wrap = scanner.nextInt();


        scanner.close();


        int chocolates = money / price;
        int wrappers = chocolates;


        while (wrappers >= wrap) {
            int newChocolates = wrappers / wrap;
            chocolates += newChocolates;
            wrappers = wrappers % wrap + newChocolates;
        }

        System.out.println("Максимум шоколадок: " + chocolates);
    }
}