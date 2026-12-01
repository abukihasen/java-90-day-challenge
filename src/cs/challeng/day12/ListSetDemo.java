package cs.challeng.day12;
import java.util.*;

public class ListSetDemo {


    public static void main(String[] args) {

        List<Integer> arrayList = new ArrayList<>();
        List<Integer> linkedList = new LinkedList<>();
        Set<String> hashset= new HashSet<>();
        Set<String> treeSet = new TreeSet<>();

        arrayList.add(4);
        arrayList.add(7);
        arrayList.add(3);

        linkedList.add(5);
        linkedList.add(2);
        linkedList.add(8);

        treeSet.add("Ahmed");
        treeSet.add("Hassen");
        treeSet.add("Hassen");
        treeSet.add("Eman");

        hashset.add("Abubekr");
        hashset.add("Nesredin");
        hashset.add("Abubekr");
        hashset.add("Ahlam");


        // ArrayList: O(1) random access
        System.out.println("Array List At index 2 is: "+arrayList.get(2));
        System.out.println("Array List Size: "+arrayList.size());

        // LinkedList: O(n) positional access
        System.out.println("Linked List At index 1 is: "+linkedList.get(1));
        System.out.println("Linked List Size: "+linkedList.size());


        System.out.println("HashSet without duplicates: " + hashset);
        System.out.println("Hash Set Size: "+hashset.size());
        System.out.println("TreeSet sorted without duplicates: " + treeSet);
        System.out.println("Tree set Size: "+treeSet.size());

    }

}
