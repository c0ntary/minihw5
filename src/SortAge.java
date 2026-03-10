import java.util.Comparator;
import java.util.List;

public class SortAge implements SortStrategy {
    @Override
    public void sort(List<Person> list) {
        list.sort(Comparator.comparingInt(Person::getAge));
    }
}
