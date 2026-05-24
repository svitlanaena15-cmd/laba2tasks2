import java.util.Scanner;

public class Task2 {
    public static void main(String[] args) {
        //Вихідний текст (рядовий літерал)
        String text = "Hello Java.\n" +
                      "This is an example text, containing words of various lengths.\n" +
                      "Some words will be replaced.";
        System.out.println("Вихідний текст:\n" + text);

        //Сканер для введення параметрів
        Scanner scanner = new Scanner(System.in);  // Создаєм Scanner для System.in[object Object]
        System.out.print("Введіть довжину слова, яке потрібно замінити: ");
        int length = scanner.nextInt();
        scanner.nextLine(); //використання перенесення рядка
        System.out.print("Введіть рядок для заміни: ");
        String replacement = scanner.nextLine();

        System.out.println("\nПараметри: довжина = " + length + ", заміна = " + replacement);

        //Регулярний вираз для слова заданої довжини: \b позначає межу слова
        //\w відповідає літерам і цифрам (латиниця, цифри, _), {length} — рівно length символів
        String regex = "\\b\\w{" + length + "}\\b";
        String result = text.replaceAll(regex, replacement);  //replaceAll() замінює всі входження шаблону[object Object]

        System.out.println("\nОброблений текст:\n" + result);
        scanner.close();
    }
}
