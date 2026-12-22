import java.util.Scanner;

class GFG {
    public static void add(int n, int sum) {
        if (n == 0) {
            System.out.println(sum);
            return;
        }

        sum += n;
        add(n - 1, sum);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        add(n, 0);
    }
}
