/* see: https://rosettacode.org/wiki/Hello_world/Web_server

This is an older way of implementing a simple HTTP web server (circa JDK 1.6).

*/

import com.sun.net.httpserver.HttpServer;

void main() throws IOException {
    var host = InetAddress.getLoopbackAddress();
    var address = new InetSocketAddress(host, 8080);
    var server = HttpServer.create(address, 0);
    server.createContext("/", exchange -> {
        IO.println("serving /");

        var respHeaders = exchange.getResponseHeaders();
        respHeaders.add("Content-Type", "text/plain; charset=UTF-8");

        var message = "Goodbye, World!";
        var respBody = message.getBytes();

        exchange.sendResponseHeaders(200, respBody.length);

        try (var outputStream = exchange.getResponseBody()) {
            outputStream.write(respBody);
        }
    });
    server.setExecutor(null);
    server.start();
    IO.println("Server is up and listening on: %s".formatted(address));
}
