import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner console = new Scanner(System.in);
        HES hes = new HES();

        String action;
        while (true) {
            System.out.println("Выберите действие:\n" +
                    "1. Ввести/изменить данные ЖЭС;\n" +
                    "2. Рассчитать общую задолженность;\n" +
                    "3. Вывести подробную информацию;\n" +
                    "4. Закончить работу.");
            action = console.nextLine();
            boolean flag = false;
            switch (action) {
                case "1" -> hes.inputData(console);
                case "2" -> System.out.printf("Общая задолженность: %.2f\n", hes.calculateTotalDebt());
                case "3" -> hes.printSummary();
                case "4" -> flag = true;
                default -> System.out.println("Неизвестное действие");
            }

            if (flag) {
                break;
            }
        }

        console.close();
    }
}
