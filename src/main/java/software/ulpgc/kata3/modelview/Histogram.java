package software.ulpgc.kata3.modelview;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

public class Histogram implements Iterable<Integer>{
    private final Map<Integer, Integer> map;

    public Histogram() {
        this.map = new HashMap<>();
    }

    public void put(Integer integer) {map.put(integer, count(integer)+1);}

    public Integer count(Integer integer) {
        return map.getOrDefault(integer, 0);
    }

    @Override
    public Iterator<Integer> iterator() {
        return map.keySet().iterator();
    }

    public int size() {
        return map.size();
    }
}
