import java.util.Comparator;
import java.util.List;

public class SortSalary implements SortStrategy {
    @Override
    public void sort(List<Person> list) {
        list.sort(Comparator.comparingDouble(Person::getSalary));
    }
}
