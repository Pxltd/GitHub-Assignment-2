package GA2;
import java.util.Scanner;

public class GroupAssignment {

    public static int[] createArray() {
        Scanner scan = new Scanner(System.in);
        System.out.print("Enter array size: ");
        int size = scan.nextInt();
        int[] arr = new int[size];
        for (int i = 0; i<size; i++)
        {
            arr[i] = (int)(Math.random()*100);
        }
        scan.close();
        return arr;
    }

    public static void main(String[] args) {

    }
}
