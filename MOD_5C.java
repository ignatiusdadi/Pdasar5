import java.util.Scanner;
public class MOD_5C {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int bil = 1;
        int batas;
        System.out.print("Masukkan batas nilai : ");
        batas = Integer.parseInt(input.nextLine());
        do {
            System.out.println(" " + bil);
            bil++;
        } while (bil <= batas);
        input.close();
    }
}