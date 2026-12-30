import java.io.FileInputStream;
import java.util.ArrayList;
public class TestSonar {
    private String password = "123456";
    public void test() {
        int unusedVariable = 100;
        String name = null;
        System.out.println(name.length());
        String a = "hello";
        String b = "hello";
        if (a == b) {
            System.out.println("Equal");
        }
        try {
            int result = 10 / 0;
            System.out.println(result);
        } catch (Exception e) {
        }
        try {
            FileInputStream file = new FileInputStream("test.txt");
            file.read();
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (true) {
            System.out.println("Always true");
        } else {
            System.out.println("Never happens");
        }
    }
    public void emptyMethod() {
    }
}
