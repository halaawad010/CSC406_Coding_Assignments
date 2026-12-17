// Name: Hala Awad, ID: 0621038, Email: hhawad@cn.edu

public class Summation {

	public static void main(String[] args) {

		double partOne = 1.0;
		double partTwo = 2.0;
                double summation = 0.0;

		for (partOne = 1.0; partOne <= 624.0; partOne += 1.0) {
                        summation = summation + (1.0 / (Math.sqrt(partOne) + Math.sqrt(partTwo)));
                        System.out.println(summation);
			partTwo = partTwo + 1.0;
		}
                System.out.println("Summation: " + summation);
	}
}
