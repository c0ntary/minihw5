import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ManualData implements Data {

    private final Scanner scanner = new Scanner(System.in);

    @Override
    public List<Person> loadData(int count) {
        List<Person> list = new ArrayList<>();

        for (int i = 0; i < count; i++) {
            System.out.println("Введите имя:");
            String inputname;

            while (true) {
                inputname = scanner.nextLine().trim();
                if (inputname.matches("[a-zA-Zа-яА-Я]+")) {
                    break;
                }
                System.out.println("Ошибка: можно вводить только буквы. Попробуйте снова.");
            }
            int age;
            while (true) {
                System.out.print("Введите возраст: ");
                String input = scanner.nextLine();
                try {
                    age = Integer.parseInt(input);
                    if (age <= 15) {
                        System.out.println("Возраст должен быть больше 16. Попробуйте снова.");
                        continue;
                    }
                    break;
                } catch (NumberFormatException e) {
                    System.out.println("Ошибка: введите число. Попробуйте снова.");
                }
            }
            System.out.println("Введите зарплату:");
            double salary = Double.parseDouble(scanner.nextLine());

            try {
                list.add(new Person.Builder()
                        .setName(inputname)
                        .setAge(age)
                        .setSalary(salary)
                        .build());
            } catch (Exception e) {
                System.out.println("Ошибка: " + e.getMessage());
                i--;
            }
        }
        return list;
    }
}
