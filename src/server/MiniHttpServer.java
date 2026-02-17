package server;

import java.io.*;
import java.net.*;

public class MiniHttpServer {

    public static void main(String[] args) throws Exception {
        ServerSocket server = new ServerSocket(8080);
        System.out.println("Server started on 8080");

        while (true) {
            Socket socket = server.accept();

            new Thread(() -> handle(socket)).start();
        }
    }

    private static void handle(Socket socket) {
        try (
                BufferedReader in = new BufferedReader(
                        new InputStreamReader(socket.getInputStream()));
                OutputStream out = socket.getOutputStream()
        ) {
            String line;
            while (!(line = in.readLine()).isEmpty()) {
                System.out.println(line);
            }

            String response =
                    "HTTP/1.1 200 OK\r\n" +
                            "Content-Type: text/plain\r\n\r\n" +
                            "Hello from server";

            out.write(response.getBytes());
            out.flush();
            socket.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

