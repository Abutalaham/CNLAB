import java.io.*;
import java.net.*;
import java.util.*;

class Server {
    public static void main(String args[]) throws Exception {
        ServerSocket ss = new ServerSocket(4000);
        System.out.println("Server ready...");

        Socket s = ss.accept();

        Scanner in = new Scanner(s.getInputStream());
        String fname = in.next();

        PrintWriter out = new PrintWriter(s.getOutputStream(), true);
        File f = new File(fname);

        if (f.exists()) {
            Scanner fin = new Scanner(f);
            while (fin.hasNextLine())
                out.println(fin.nextLine());
            fin.close();
        } else {
            out.println("File not found");
        }

        s.close();
        ss.close();
    }
}

