import java.util.*;

class CRC1 {
    static int[] divide(int[] dividend, int[] divisor) {
        int[] rem = dividend.clone();

        for (int i = 0; i <= rem.length - divisor.length; i++) {
            if (rem[i] == 1) {
                for (int j = 0; j < divisor.length; j++) {
                    rem[i + j] = rem[i + j] ^ divisor[j];
                }
            }
        }
        return rem;
    }

    public static void main(String args[]) {
        Scanner s = new Scanner(System.in);

        System.out.println("Enter no of bits:");
        int n = s.nextInt();

        int[] data = new int[n];

        System.out.println("Enter data bits:");
        for (int i = 0; i < n; i++) {
            data[i] = s.nextInt();
        }

        System.out.println("Enter no of divisor bits:");
        int m = s.nextInt();

        int[] divisor = new int[m];

        System.out.println("Enter divisor bits:");
        for (int i = 0; i < m; i++) {
            divisor[i] = s.nextInt();
        }

        int len = n + m - 1;
        int[] dividend = new int[len];

        for (int i = 0; i < n; i++) {
            dividend[i] = data[i];
        }

        System.out.println("\nDividend after appending zeros:");
        for (int i = 0; i < len; i++) {
            System.out.print(dividend[i] + " ");
        }

        int[] remainder = divide(dividend, divisor);

        int[] codeword = new int[len];

        for (int i = 0; i < len; i++) {
            codeword[i] = dividend[i] ^ remainder[i];
        }

        System.out.println("\n\nCodeword after appending remainder:");
        for (int i = 0; i < len; i++) {
            System.out.print(codeword[i] + " ");
        }

        int[] received = new int[len];

        System.out.println("\n\nReceived CRC code:");
        for (int i = 0; i < len; i++) {
            received[i] = s.nextInt();
        }

        int[] receivedRemainder = divide(received, divisor);

        boolean error = false;

        for (int i = 0; i < receivedRemainder.length; i++) {
            if (receivedRemainder[i] != 0) {
                error = true;
                break;
            }
        }

        if (error) {
            System.out.println("ERROR!!!!!");
        } else {
            System.out.println("NO ERROR");
        }

        s.close();
    }
}
