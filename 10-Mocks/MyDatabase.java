package put.io.testing.mocks;

import java.util.Collections;
import java.util.List;

import put.io.students.fancylibrary.database.IFancyDatabase;

/**
 * Task 1: A hand-rolled mock for IFancyDatabase that always returns
 * an empty list and never touches a real database.
 */
public class MyDatabase implements IFancyDatabase {

    @Override
    public void connect() {
        // do nothing
    }

    @Override
    public void close() {
        // do nothing
    }

    @Override
    public <T> void persist(T object) {
        // do nothing
    }

    @Override
    public <T> List<T> queryAll() {
        return Collections.emptyList();
    }
}
