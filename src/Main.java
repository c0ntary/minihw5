import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\nМЕНЮ");
            System.out.println("1. Загрузить данные из файла");
            System.out.println("2. Сгенерировать случайные данные");
            System.out.println("3. Ввести данные вручную");
            System.out.println("4. Выход");
            System.out.println("\nСделайте выбор:");

            int choice = Integer.parseInt(scanner.nextLine());
            if (choice == 4) break;

            System.out.println("Введите количество элементов:");
            int count = Integer.parseInt(scanner.nextLine());

            Data provider = switch (choice) {
                case 1 -> new FileData("data.txt");
                case 2 -> new RandomData();
                case 3 -> new ManualData();
                default -> null;
            };

            if (provider == null) continue;

            List<Person> list = provider.loadData(count);

            System.out.println("Выберите сортировку:");
            System.out.println("1. По имени");
            System.out.println("2. По возрасту");
            System.out.println("3. По зарплате");

            int sortChoice = Integer.parseInt(scanner.nextLine());

            SortStrategy strategy = switch (sortChoice) {
                case 1 -> new SortName();
                case 2 -> new SortAge();
                case 3 -> new SortSalary();
                default -> null;
            };

            if (strategy == null) continue;

            strategy.sort(list);

            System.out.println("\nОтсортированный список:");
            list.forEach(System.out::println);
        }
    }
}
