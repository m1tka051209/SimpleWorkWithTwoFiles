import java.io.FileInputStream;

public class Main {
    static boolean flag = true;
    static boolean flagForLength = true;

    public static void main(String[] args) throws Exception {
        FileInputStream in1 = new FileInputStream("a.txt");
        FileInputStream in2 = new FileInputStream("b.txt");

        int count = 0;
        int position = 0;
        int posWithError = 0;

        while (true) {
            int c1 = in1.read();
            int c2 = in2.read();


            if (c1 == -1 && c2 == -1) {
                break;
            }
            position++;

            if (c1 == -1 || c2 == -1) {
                flagForLength = false;
                System.out.println("This files have different length!");
                break;
            }

            if (c1 == c2) {
                flag = true;
            }

            if (c1 != c2) {
                flag = false;
                posWithError = position;
                System.out.println("Difference at position: " + posWithError);
                break;
            }
        }
        if (flag && flagForLength) {
            System.out.println("All right!");
        }

        in1.close();
        in2.close();
    }
}
