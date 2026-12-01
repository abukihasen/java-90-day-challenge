package cs.challeng.day13;
import java.util.Map;
import java.util.HashMap;

public class HashMapDemo {

    public static void main(String[] args) {

        Map<String, String> map=new HashMap<>();

        map.put("101","Abubekr");
        map.put("102",null);
        map.put("103","Salih");
        map.put("104","Hassen");
        map.put("105","Eman");
        map.put("106","Ahlam");
        map.put("107","Nesredin");
        map.put("108","Abdreak");
        map.put("109",null);
        map.put(null,"Ebisa");
            // What is collision?
        //Two different keys can have the same hash code or bucket index.
        System.out.println("Student name at Key(id) 101 is: " + map.get("101"));
        System.out.println("Student name using null Key(id) is: " + map.get(null));
        System.out.println("Student name value null at key 109 is: " + map.get("109"));


        System.out.println("Check key 108 is exist: "+ map.containsKey("109"));
        System.out.println("Check value Nesredin is exist: "+ map.containsValue("Nesredin"));

        System.out.println("is the map empty: "+ map.isEmpty());
        System.out.println("Size of the map: "+ map.size());


        System.out.println("Get All the keys from the map: "+map.keySet());
        System.out.println("Get All the Values From the map: "+map.values());

//        What is Treeification?
//    When too many entries collide in one bucket, Java can convert the bucket's linked list into a Red-Black Tree.
//    This improves lookup performance in heavily collided buckets.
//    The commonly documented threshold is 8 entries, subject to additional conditions such as table capacity.


    }
}
