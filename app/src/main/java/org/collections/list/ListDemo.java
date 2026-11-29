package org.collections.list;

import java.util.ArrayList;
import java.util.List;

public class ListDemo {

    public static void main(String[] args) {
        int[] arr = new int[10]; // Fixed sized array

        List<Integer> arrayList = new ArrayList<>(); // Dynamic sized array
        arrayList.add(1);
        arrayList.add(2);
        arrayList.add(3);
        System.out.println(arrayList);

        System.out.println("Check for index and return the value: "+arrayList.get(1)); // Check for Index and return the value

        //noinspection ForLoopReplaceableByForEach
        for(int i=0; i<arrayList.size(); i++) {
            System.out.print(arrayList.get(i)+" ");
        }
        System.out.println();

        for(int x: arrayList) {
            System.out.print(x+" ");
        }
        System.out.println();

        System.out.println("Does the array list contains: "+arrayList.contains(5)); // Search for value
        System.out.println("Does the array list contains: "+arrayList.contains(1)); // Search for value


    }
}
