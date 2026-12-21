/* see: https://rosettacode.org/wiki/Echo_server

Straight-forward implementation of an echo server in base Java.
This solution serves multiple clients at a time using virtual threads.
SO_TIMEOUT is set to ensure the client will not hang the server's read forever.
Main idea: use a buffer to manually transfer bytes from in to out.

Connect with: $ nc localhost 12321

*/

void processClient(Socket client) {
    try (var in = client.getInputStream();
            var out = client.getOutputStream()) {
        var remoteAddress = client.getRemoteSocketAddress();
        System.out.println("New client connected from: %s".formatted(remoteAddress));

        var buffer = new byte[8192];
        var bytesRead = 0;
        while ((bytesRead = in.read(buffer)) >= 0) {
            out.write(buffer, 0, bytesRead);
            out.flush();
        }

        System.out.println("Client disconnected...");
    } catch (SocketTimeoutException _) {
        System.err.println("Client socket timeout");
    } catch (Exception ex) { // Catch-all, so one bad client would not drop the server!
        System.err.println("Exception in client connection");
        ex.printStackTrace();
    }
}

void main() throws IOException {
    var host = InetAddress.getLoopbackAddress();
    var address = new InetSocketAddress(host, 12321);
    try (var executor = Executors.newVirtualThreadPerTaskExecutor();
            var server = new ServerSocket()) {
        server.setReuseAddress(true);
        server.bind(address);
        System.out.println("Server is up and listening on: %s".formatted(address));
        while (!server.isClosed()) {
            var client = server.accept();
            client.setSoTimeout(60_000);
            executor.submit(() -> processClient(client));
        }
    }
}
