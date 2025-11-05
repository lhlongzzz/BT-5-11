import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

class ListSortable<E extends Comparable<E>> {
    private List<E> elements = new ArrayList<>();

    public void add(E e) {
        elements.add(e);
    }

    public void sort() {
        Collections.sort(elements);
    }

    public void print() {
        for (E e : elements) {
            System.out.println(e);
        }
    }
}