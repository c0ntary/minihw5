import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class RandomData implements Data {

    private static final String[] NAMES = {"Иван", "Петя", "Вася", "Аня", "Оля"};

    @Override
    public List<Person> loadData(int count) {
        Random r = new Random();
        List<Person> list = new ArrayList<>();

        for (int i = 0; i < count; i++) {
            list.add(new Person.Builder()
                    .setName(NAMES[r.nextInt(NAMES.length)])
                    .setAge(r.nextInt(100))
                    .setSalary(3000 + r.nextDouble() * 100)
                    .build());
        }
        return list;
    }
}
