/* see: https://rosettacode.org/wiki/Hello_world/Web_server

This is an older way of implementing a simple HTTP web server (circa JDK 1.6).

*/

import java.nio.charset.StandardCharsets;

import com.sun.net.httpserver.HttpServer;

void main() throws IOException {
    var host = InetAddress.getLoopbackAddress();
    var address = new InetSocketAddress(host, 8080);
    var server = HttpServer.create(address, 0);
    server.createContext("/", exchange -> {
        var remoteAddress = exchange.getRemoteAddress();
        IO.println("serving / to: %s".formatted(remoteAddress));

        var respHeaders = exchange.getResponseHeaders();
        respHeaders.add("Content-Type", "text/plain; charset=UTF-8");

        var message = "Goodbye, World!";
        var respBody = message.getBytes(StandardCharsets.UTF_8);

        exchange.sendResponseHeaders(200, respBody.length);

        try (var out = exchange.getResponseBody()) {
            out.write(respBody);
            out.flush();
        }
    });
    server.setExecutor(null);
    server.start();
    IO.println("Server is up and listening on: %s".formatted(address));
}
