
package i_arrayList;

import java.util.Arrays;
import java.util.LinkedList;
import java.util.ListIterator;

public class LinkedList_4 {

    public static void main(String[] args) {

        LinkedList<String> colors = new LinkedList<>(
            Arrays.asList("Black", "White", "Green", "Red")
        );

        for (String color : colors) {
            System.out.print(color + " ");
        }
        System.out.println();

        for (int i = 0; i < colors.size(); ++i) {
            System.out.print(colors.get(i) + " ");
        }
        System.out.println();

        // using ListIterator
        ListIterator<String> listIterator = colors.listIterator();

        while (listIterator.hasNext()) {
            System.out.print(listIterator.next() + " ");
        }
        System.out.println();

        while (listIterator.hasPrevious()) {
            System.out.print(listIterator.previous() + " ");
        }
        System.out.println();
    }
}
