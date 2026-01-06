
public class Demo {
    String name;
    String classname;
    int age;

    public Demo(String name, String classname, int age){
        this.name=name;
        this.classname = classname;
        this.age = age;
    }

    public static void main(String[] args) {

        Demo d12 = new Demo("Sharad Pawar","Compute Science B",22);
        System.out.println("Student Detils" +d12);

    }
}
