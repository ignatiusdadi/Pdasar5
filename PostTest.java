import java.util.Scanner;

public class PostTest {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int batas;

        System.out.print("Masukkan batas nilai : ");
        batas = Integer.parseInt(input.nextLine());

        for (int bil = 1; bil <= batas; bil++) {
            if (bil % 2 == 0) {
                System.out.println(bil + " -> bilangan genap");
            } else {
                System.out.println(bil + " -> bilangan ganjil");
            }
        }

        input.close();
    }
}