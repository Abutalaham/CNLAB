import java.util.*;

class B {
    static final int MAX = 999;
    int n, d[];

    B(int n) {
        this.n = n;
        d = new int[n + 1];
    }

    void BE(int s, int a[][]) {
        Arrays.fill(d, MAX);
        d[s] = 0;

        for (int k = 1; k < n; k++)
            for (int i = 1; i <= n; i++)
                for (int j = 1; j <= n; j++)
                    if (a[i][j] != MAX && d[i] != MAX)
                        d[j] = Math.min(d[j], d[i] + a[i][j]);

        for (int i = 1; i <= n; i++)
            for (int j = 1; j <= n; j++)
                if (a[i][j] != MAX && d[i] != MAX &&
                    d[j] > d[i] + a[i][j]) {
                    System.out.println("Negative cycle");
                    return;
                }

        for (int i = 1; i <= n; i++)
            System.out.println("Distance to " + i + " = " + d[i]);
    }

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter number of vertices:");
        int n = sc.nextInt();
        int a[][] = new int[n + 1][n + 1];

        System.out.println("Enter adjacency matrix:");
        for (int i = 1; i <= n; i++)
            for (int j = 1; j <= n; j++) {
                int w = sc.nextInt();
                a[i][j] = (i == j) ? 0 : (w == 0 ? MAX : w);
            }

        System.out.println("Enter source:");
        int s = sc.nextInt();

        if (s >= 1 && s <= n)
            new B(n).BE(s, a);
        else
            System.out.println("Invalid source");

        sc.close();
    }
}
