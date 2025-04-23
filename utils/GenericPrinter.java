
package utils;

import java.util.List;

public class GenericPrinter<T> {
    public void printList(List<T> list) {
        for (T item : list) {
            System.out.println(item);
        }
    }
}
