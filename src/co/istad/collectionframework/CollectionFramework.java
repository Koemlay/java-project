package co.istad.collectionframework;

import java.util.ArrayList;
import java.util.List;

public class CollectionFramework {
    public static void main(String[] args) {
        // How to create array list
        // 1. use Polymorphism
        List<Integer> numbers = new ArrayList<>();

        // 2.normal
        ArrayList<Integer> normalNumbers = new ArrayList<>();

        System.out.println(numbers);
        System.out.println(normalNumbers);
    }
}
