import java.util.*;

class SelectiveRepeat {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of frames: ");
        int n = sc.nextInt();

        System.out.print("Enter window size: ");
        int w = sc.nextInt();

        boolean ack[] = new boolean[n];
        int base = 0;

        while (base < n) {
            int end = Math.min(base + w, n);

            for (int i = base; i < end; i++)
                if (!ack[i])
                    System.out.println("Sending Frame " + (i + 1));

            System.out.print("Enter ACK (0 for no ACK): ");
            int a = sc.nextInt();

            if (a >= 1 && a <= n) {
                ack[a - 1] = true;
                System.out.println("ACK received for Frame " + a);
            } else
                System.out.println("No ACK received");

            while (base < n && ack[base])
                base++;
        }

        System.out.println("All frames transmitted successfully!");
        sc.close();
    }
}
