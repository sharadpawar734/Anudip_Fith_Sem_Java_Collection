import java.lang.reflect.Array;
import java.util.ArrayList;

public class Ar_String {
    public static void main(String[] args) {

     ArrayList <String> al = new ArrayList<>(10);
        al.add("oragange");
        al.add("Apple");
        al.add("Mango");
        al.add("1");
        al.add(null);
        System.out.println(al);
        al.remove(2);
        System.out.println(al);
        System.out.println(al.size());
        al.set(3,"Greps");
        System.out.println(al);
        System.out.println(al.get(0));
    }
}
