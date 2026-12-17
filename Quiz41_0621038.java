
// Name: Hala Awad, ID: 0621038, Email: hhawad@cn.edu

public class ArrayRotation {

    public static void main(String[] args) {


        System.out.println("Name: Hala Awad");
        System.out.println("ID: 0621038");
        System.out.println("Email: hhawad@cn.edu");


        int[] myList = {10, 20, 30, 40, 50, 60, 70, 80, 90};


        System.out.print("Before shift: ");
        for (int num : myList) {
            System.out.print(num + " ");
        }
        System.out.println();


        rotateRight(myList, 3);


        System.out.print("After shift: ");
        for (int num : myList) {
            System.out.print(num + " ");
        }
    }


    public static void rotateRight(int[] arr, int n) {
        int len = arr.length;

        n = n % len;


        int[] temp = new int[n];


        System.arraycopy(arr, len - n, temp, 0, n);


        for (int i = len - 1; i >= n; i--) {
            arr[i] = arr[i - n];
        }


        System.arraycopy(temp, 0, arr, 0, n);
    }
}
