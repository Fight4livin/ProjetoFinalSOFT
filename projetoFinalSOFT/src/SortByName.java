import java.util.*;

public class SortByName implements Comparator<Individuo> {

    @Override
    public int compare(Individuo o1, Individuo o2) {
        return o1.getNome().compareTo(o2.getNome());
    }
}
