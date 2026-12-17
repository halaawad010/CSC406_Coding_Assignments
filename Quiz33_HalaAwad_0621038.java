
// Name: Hala Awad, ID: 0621038, Email: hhawad@cn.edu

public class MultiplicationTable {
    public static void main(String[] args) {

        System.out.println("Name: Hala Awad");
        System.out.println("ID: 0621038");
        System.out.println("Email: hhawad@cn.edu");
        System.out.println();
        System.out.println("Multiplication Table");
        System.out.print("   ");


        for (int i = 1; i <= 9; i++) {
            System.out.printf("%-3d", i);
        }
        System.out.println();
        System.out.println("--------------------------------");


        for (int i = 1; i <= 9; i++) {
            System.out.printf("%-2d | ", i);

            for (int j = 1; j <= 9; j++) {
                System.out.printf("%-3d", (i * j));
            }
            System.out.println();
        }
    }
}
