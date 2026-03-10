import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.List;

public class FileData implements Data {

    private final String filePath;

    public FileData(String filePath) {
        this.filePath = filePath;
    }

    @Override
    public List<Person> loadData(int count) {
        List<Person> list = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = br.readLine()) != null && list.size() < count) {
                String[] parts = line.split(",");
                if (parts.length != 3) continue;

                String name = parts[0].trim();
                int age = Integer.parseInt(parts[1].trim());
                double salary = Double.parseDouble(parts[2].trim());

                list.add(new Person.Builder()
                        .setName(name)
                        .setAge(age)
                        .setSalary(salary)
                        .build());
            }
        } catch (Exception e) {
            System.out.println("Ошибка чтения файла: " + e.getMessage());
        }
        return list;
    }
}
