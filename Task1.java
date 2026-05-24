import java.util.Random;

public class Task1 {
    public static void main(String[] args) {
        // Генеруємо випадкове трицифрове число (від 100 до 999)
        Random rand = new Random();
        int number = 100 + rand.nextInt(900);  // nextInt(900) дає 0..899[object Object]
        System.out.println("Випадкове число: " + number);

        //Перевертаємо цифри: перетворюємо число на рядок і використовуємо reverse()
        String s = String.valueOf(number);
        String reversed = new StringBuilder(s).reverse().toString(); // reverse() перевертає рядок[object Object]
        System.out.println("Перевернуте число: " + reversed);
    }
}
