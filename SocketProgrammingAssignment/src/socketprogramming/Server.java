package socketprogramming;

import java.io.*;
import java.net.*;
import java.text.SimpleDateFormat;
import java.util.*;
import java.util.Base64;

public class Server {

   
    static Map<String, Map<String, Integer>> data = new HashMap<>();

    public static void main(String[] args) throws Exception {

       
        Map<String, Integer> setA = new HashMap<>();
        setA.put("One", 1);
        setA.put("Two", 2);

        Map<String, Integer> setB = new HashMap<>();
        setB.put("Three", 3);
        setB.put("Four", 4);

        Map<String, Integer> setC = new HashMap<>();
        setC.put("Five", 5);
        setC.put("Six", 6);

        Map<String, Integer> setD = new HashMap<>();
        setD.put("Seven", 7);
        setD.put("Eight", 8);

        Map<String, Integer> setE = new HashMap<>();
        setE.put("Nine", 9);
        setE.put("Ten", 10);

        data.put("SetA", setA);
        data.put("SetB", setB);
        data.put("SetC", setC);
        data.put("SetD", setD);
        data.put("SetE", setE);

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Port Number: ");
        int port = sc.nextInt();

        ServerSocket serverSocket = new ServerSocket(port);

        System.out.println("Server Started...");
        System.out.println("Waiting for Client...");

        while (true) {
            Socket socket = serverSocket.accept();

            System.out.println("Client Connected");

          
            new ClientHandler(socket).start();
        }
    }

    static class ClientHandler extends Thread {

        Socket socket;

        ClientHandler(Socket socket) {
            this.socket = socket;
        }

        public void run() {

            try {

                BufferedReader br = new BufferedReader(
                        new InputStreamReader(socket.getInputStream()));

                PrintWriter pw = new PrintWriter(socket.getOutputStream(), true);

               
                String encryptedMessage = br.readLine();

               
                String message = decrypt(encryptedMessage);

                System.out.println("Client Message: " + message);

                String[] parts = message.split("-");

                if (parts.length != 2) {
                    pw.println(encrypt("INVALID FORMAT"));
                    socket.close();
                    return;
                }

                String setName = parts[0];
                String keyName = parts[1];

                if (data.containsKey(setName)) {

                    Map<String, Integer> subset = data.get(setName);

                    if (subset.containsKey(keyName)) {

                        int n = subset.get(keyName);

                        for (int i = 0; i < n; i++) {

                            String currentTime =
                                    new SimpleDateFormat("dd-MM-yyyy HH:mm:ss")
                                            .format(new Date());

                           
                            pw.println(encrypt(currentTime));

                            Thread.sleep(1000);
                        }

                    } else {
                        pw.println(encrypt("EMPTY"));
                    }

                } else {
                    pw.println(encrypt("EMPTY"));
                }

                socket.close();

            } catch (Exception e) {
                System.out.println(e);
            }
        }
    }

   
    public static String encrypt(String str) {
        return Base64.getEncoder().encodeToString(str.getBytes());
    }

   
    public static String decrypt(String str) {
        return new String(Base64.getDecoder().decode(str));
    }
}