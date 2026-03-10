import java.util.Comparator;
import java.util.List;

public class SortName implements SortStrategy {
    @Override
    public void sort(List<Person> list) {
        list.sort(Comparator.comparing(Person::getName));
    }
}
