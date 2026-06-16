import java.util.Scanner;

public class search {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the number to search:");
        int n = sc.nextInt();

        int[] marks = {23, 78, 99, 80};

        for (int i = 0; i < marks.length; i++) {
            if (marks[i] == n) {
                System.out.println("Mark found");
                sc.close();
                return;
            }
        }

        System.out.println("Mark not found");
        sc.close();
    }
}