/* see: https://rosettacode.org/wiki/Echo_server

Straight-forward implementation of an echo server in base Java.
This solution serves one client at a time -- nothing fancy.

Connect with: $ nc localhost 12321

*/

import java.nio.charset.StandardCharsets;

void processClient(Socket client) {
    try (var out = new BufferedWriter(new OutputStreamWriter(client.getOutputStream(), StandardCharsets.UTF_8));
            var in = new BufferedReader(new InputStreamReader(client.getInputStream(), StandardCharsets.UTF_8))) {
        var remoteAddress = client.getRemoteSocketAddress();
        IO.println("New client connected from: %s".formatted(remoteAddress));

        String line;
        while ((line = in.readLine()) != null) {
            IO.println("Echoing line: %s".formatted(line));
            out.append(line).append('\n');
            out.flush();
        }

        IO.println("Client disconnected...");
    } catch (SocketTimeoutException _) {
        IO.println("Client socket timeout");
    } catch (Exception ex) { // Catch-all, so one bad client would not drop the server!
        IO.println("Exception in client connection");
        ex.printStackTrace();
    }
}

void main() throws IOException {
    var host = InetAddress.getLoopbackAddress();
    var address = new InetSocketAddress(host, 12321);
    try (var server = new ServerSocket()) {
        server.setReuseAddress(true);
        server.bind(address);
        IO.println("Server is up and listening on: %s".formatted(address));
        while (true) {
            var client = server.accept();
            client.setSoTimeout(5000);
            processClient(client);
        }
    }
}
