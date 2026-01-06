import java.io.File;

public class craete_File {
    public static void main(String[] args) {

        File file = new File("C:\\Users\\DELL\\IdeaProjects\\AnudipAJP_Course\\src\\progaram.txt");

        try {
            if (file.createNewFile()){
                System.out.println("File is Sucessfully  create File");
            }else {
                System.out.println("File Not Create");
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
