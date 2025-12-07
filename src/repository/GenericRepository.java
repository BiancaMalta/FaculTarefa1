package repository;

import java.util.*;

public class GenericRepository<T> {
    private final List<T> data = new ArrayList<>();
    public void add(T t){ data.add(t); }
    public boolean remove(T t){ return data.remove(t); }
    public List<T> list(){ return Collections.unmodifiableList(data); }
    public Optional<T> find(java.util.function.Predicate<T> p){ return data.stream().filter(p).findFirst(); }
}
