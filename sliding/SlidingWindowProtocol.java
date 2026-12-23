import java.util.Scanner;

public class SlidingWindowProtocol {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the total number of frames: ");
        int totalFrames = scanner.nextInt();

        System.out.print("Enter the window size: ");
        int windowSize = scanner.nextInt();

        int base = 0;

        while (base < totalFrames) {
            int end = Math.min(base + windowSize, totalFrames);

            System.out.println("\n--- Current Window ---");

            for (int i = base; i < end; i++) {
                System.out.println("Sending Frame " + i);
            }

            System.out.print("Enter ACK (-1 for NACK/Timeout): ");
            int ack = scanner.nextInt();

            if (ack == -1) {
                System.out.println("NACK/Timeout received. Retransmitting current window.");
            } 
            else if (ack >= base && ack < end) {
                System.out.println("ACK received for Frame " + ack + ". Sliding the window.");
                base = ack + 1;
            } 
            else {
                System.out.println("Invalid ACK. Retransmitting current window.");
            }
        }

        System.out.println("\nAll frames sent successfully!");

        scanner.close();
    }
}

