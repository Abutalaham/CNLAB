import java.io.*;
import java.net.*;
import java.util.*;

class Client {
    public static void main(String args[]) throws Exception {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter file name:");
        String fname = sc.next();

        Socket s = new Socket("127.0.0.1", 4000);

        PrintWriter out = new PrintWriter(s.getOutputStream(), true);
        out.println(fname);

        Scanner in = new Scanner(s.getInputStream());

        while (in.hasNextLine())
            System.out.println(in.nextLine());

        s.close();
        sc.close();
    }
}