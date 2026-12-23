import java.util.*;

class LBA {
    public static void main(String args[]) {
        Scanner s = new Scanner(System.in);

        System.out.println("Enter bucket capacity:");
        int cap = s.nextInt();

        System.out.println("Enter number of inputs:");
        int n = s.nextInt();

        int pkt[] = new int[n];

        System.out.println("Enter output data rate:");
        int dr = s.nextInt();

        System.out.println("Enter input values:");
        for (int i = 0; i < n; i++)
            pkt[i] = s.nextInt();

        int remain = 0;

        for (int i = 0; i < n; i++) {
            if (pkt[i] > cap) {
                System.out.println("Packet rejected");
                continue;
            }

            if (pkt[i] + remain > cap) {
                System.out.println("Packet rejected");
                continue;
            }

            remain += pkt[i];

            int op = Math.min(remain, dr);
            remain -= op;

            System.out.println("Packet transmitted: " + op);
            System.out.println("Remaining capacity: " + remain);
        }

        s.close();
    }
}
