
// Name: Hala Awad, ID: 0621038, Email: hhawad@cn.edu

public class Summation {
    public static void main(String[] args) {
        double sum = 0.0;


        sum += 1.0 / (1 + Math.sqrt(2));


        for (int i = 2; i <= 624; i++) {
            sum += 1.0 / (Math.sqrt(i) + Math.sqrt(i + 1));
        }


        System.out.printf("Summation: %.14f\n", sum);
    }
}
