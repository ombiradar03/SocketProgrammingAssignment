package socketprogramming;

import java.io.*;
import java.net.*;
import java.util.Base64;
import java.util.Scanner;

public class Client {

    public static void main(String[] args) throws Exception {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Server IP: ");
        String ip = sc.nextLine();

        System.out.print("Enter Port Number: ");
        int port = sc.nextInt();

        sc.nextLine();

        Socket socket = new Socket(ip, port);

        BufferedReader br = new BufferedReader(
                new InputStreamReader(socket.getInputStream()));

        PrintWriter pw = new PrintWriter(socket.getOutputStream(), true);

        System.out.print("Enter Message (Example: SetA-Two): ");
        String message = sc.nextLine();

       
        String encryptedMessage = encrypt(message);

       
        pw.println(encryptedMessage);

        System.out.println("\nResponses From Server:\n");

        String response;

        while ((response = br.readLine()) != null) {

          
            String decrypted = decrypt(response);

            System.out.println(decrypted);
        }

        socket.close();
    }

 
    public static String encrypt(String str) {
        return Base64.getEncoder().encodeToString(str.getBytes());
    }

   
    public static String decrypt(String str) {
        return new String(Base64.getDecoder().decode(str));
    }
}
