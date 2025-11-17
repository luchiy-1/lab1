import java.util.Scanner;

public class HES {
    private String district;
    private int hesNumber;
    private int numResidents;
    private double monthlyFee;
    private int numPaid;

    public HES() {
        this.district = "";
        this.hesNumber = 0;
        this.numResidents = 0;
        this.monthlyFee = 0;
        this.numPaid = 0;
    }

    public HES(String district, int hesNumber, int numResidents, double monthlyFee, int numPaid) {
        this.district = district;
        this.hesNumber = hesNumber;
        this.numResidents = numResidents;
        this.monthlyFee = monthlyFee;
        this.numPaid = numPaid;
    }

    // === Основной метод ввода данных ===
    public void inputData(Scanner console) {
        setDistrict(console);
        setHesNumber(console);
        setNumResidents(console);
        setMonthlyFee(console);
        setNumPaid(console);
    }

    // === Методы валидации ===
    private String readString(Scanner console, String prompt, int maxLen) {
        while (true) {
            System.out.println(prompt);
            String s = console.nextLine();
            if (!s.trim().isEmpty() && s.length() <= maxLen) {
                return s;
            }
            System.out.println("Некорректный ввод. Попробуйте снова.");
        }
    }

    private int readInt(Scanner console, String prompt, int minVal, int maxVal) {
        while (true) {
            System.out.println(prompt);
            if (!console.hasNextInt()) {
                System.out.println("Некорректные данные (введите целое число)!");
                console.nextLine();
                continue;
            }
            int num = console.nextInt();
            console.nextLine();
            if (num >= minVal && num <= maxVal) {
                return num;
            }
            System.out.printf("Число вне диапазона (%d-%d)!\n", minVal, maxVal);
        }
    }

    private double readDouble(Scanner console, String prompt, double minVal, double maxVal) {
        while (true) {
            System.out.println(prompt);
            if (!console.hasNextDouble()) {
                System.out.println("Некорректные данные (введите число)!");
                console.nextLine();
                continue;
            }
            double num = console.nextDouble();
            console.nextLine();
            if (num >= minVal && num <= maxVal) {
                return num;
            }
            System.out.printf("Число вне диапазона (%.2f-%.2f)!\n", minVal, maxVal);
        }
    }

    // === Сеттеры с валидацией ===
    public void setDistrict(Scanner console) {
        this.district = readString(console,
                "Введите район (макс. 50 символов):", 50);
    }

    public void setHesNumber(Scanner console) {
        this.hesNumber = readInt(console,
                "Введите номер ЖЭС (1-1000):", 1, 1000);
    }

    public void setNumResidents(Scanner console) {
        this.numResidents = readInt(console,
                "Введите число жильцов (1-100000):", 1, 100000);
    }

    public void setMonthlyFee(Scanner console) {
        this.monthlyFee = readDouble(console,
                "Введите оплату за месяц (0-100000):", 0, 100000);
    }

    public void setNumPaid(Scanner console) {
        int maxPaid = this.numResidents;
        this.numPaid = readInt(console,
                String.format("Введите число оплативших (0-%d):", maxPaid), 0, maxPaid);
    }

    // === Расчетные методы ===
    public double calculateTotalDebt() {
        return (numResidents - numPaid) * monthlyFee;
    }

    private double calculateTotalPaid() {
        return numPaid * monthlyFee;
    }

    private double calculatePaymentPercentage() {
        if (numResidents == 0) return 0.0;
        return (numPaid * 100.0) / numResidents;
    }

    // === Вывод информации ===
    public void printSummary() {
        System.out.printf("\n=== Информация о ЖЭС ===\n");
        System.out.printf("Район: %s\n", district);
        System.out.printf("Номер ЖЭС: %d\n", hesNumber);
        System.out.printf("Число жильцов: %d\n", numResidents);
        System.out.printf("Оплата за месяц: %.2f\n", monthlyFee);
        System.out.printf("Число оплативших: %d\n", numPaid);
        System.out.printf("Общая задолженность: %.2f\n", calculateTotalDebt());
        System.out.printf("Общая оплаченная сумма: %.2f\n", calculateTotalPaid());
        System.out.printf("Процент оплативших: %.1f%%\n", calculatePaymentPercentage());
    }
}