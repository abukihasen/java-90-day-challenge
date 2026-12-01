package cs.challeng.day14;
import java.util.*;


public class HashMapReview {

    public static void main(String[] args) {
        Map<String, String> students = new HashMap<>();
        List<Integer> arrayListNum = new ArrayList<>();
        Set<Integer> hashSetNum = new HashSet<>();
        Set<Integer> treeSetNum =new TreeSet<>();

        students.put("101", "Abubekr");
        students.put("102","Abdrezak");
        students.put("103","Ahmed");

        arrayListNum.add(5);
        arrayListNum.add(4);
        arrayListNum.add(9);
        arrayListNum.add(7);
        arrayListNum.add(5);

        hashSetNum.add(6);
        hashSetNum.add(4);
        hashSetNum.add(1);
        hashSetNum.add(3);
        hashSetNum.add(6);

        treeSetNum.add(9);
        treeSetNum.add(7);
        treeSetNum.add(8);
        treeSetNum.add(4);
        treeSetNum.add(9);


        System.out.println("Check ID 102 exists."+students.containsKey("102"));
        System.out.println(students.get("102"));

        System.out.println("Array list allow duplication :" + arrayListNum);
        System.out.println("HashSet doesn't allow duplicates and no guarantee on the order :" + hashSetNum);
        System.out.println("TreeSet doesn't allow duplicates and guarantee on the order:" + treeSetNum);



    }
}
