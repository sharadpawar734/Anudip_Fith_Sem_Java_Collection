import java.util.HashSet;

public class hash_set {
    public static void main(String[] args) {

        HashSet<Integer> hs = new HashSet<>(4);

        hs.add(20);
        hs.add(19);
        hs.add(30);


        System.out.println(hs);

        hs.remove(19);
        System.out.println("After removing: "+hs);

        if (hs.contains(28)){
            System.out.println("Element Found: ");
        }
    }
}
