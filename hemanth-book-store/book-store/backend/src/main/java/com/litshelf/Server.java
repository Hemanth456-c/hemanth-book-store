package com.litshelf;

import com.sun.net.httpserver.Headers;
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;
import com.sun.net.httpserver.HttpServer;

import java.io.IOException;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class Server {

    private static final int PORT = 8080;

    public static void main(String[] args) throws IOException {
        HttpServer server = HttpServer.create(new InetSocketAddress(PORT), 0);
        server.createContext("/api/books", new BooksHandler());
        server.createContext("/api/categories", new CategoriesHandler());
        server.createContext("/api/health", exchange -> sendJson(exchange, 200, JsonUtil.message("status", "ok")));
        server.setExecutor(null);
        server.start();
        System.out.println("LitShelf API running at http://localhost:" + PORT);
        System.out.println("  GET /api/books");
        System.out.println("  GET /api/books?id=1");
        System.out.println("  GET /api/books?category=Fiction&search=library");
        System.out.println("  GET /api/categories");
    }

    static class BooksHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange exchange) throws IOException {
            if (!"GET".equalsIgnoreCase(exchange.getRequestMethod())) {
                sendJson(exchange, 405, JsonUtil.message("error", "Method not allowed"));
                return;
            }

            Map<String, String> params = QueryParser.parse(exchange.getRequestURI().getQuery());
            String idParam = params.get("id");

            if (idParam != null && !idParam.isEmpty()) {
                try {
                    int id = Integer.parseInt(idParam);
                    Optional<Book> book = BookCatalog.findById(id);
                    if (book.isPresent()) {
                        sendJson(exchange, 200, JsonUtil.bookToJson(book.get()));
                    } else {
                        sendJson(exchange, 404, JsonUtil.message("error", "Book not found"));
                    }
                } catch (NumberFormatException e) {
                    sendJson(exchange, 400, JsonUtil.message("error", "Invalid book id"));
                }
                return;
            }

            String category = params.getOrDefault("category", "");
            String search = params.getOrDefault("search", "");
            List<Book> books = BookCatalog.filter(category, search);
            sendJson(exchange, 200, JsonUtil.booksToJson(books));
        }
    }

    static class CategoriesHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange exchange) throws IOException {
            if (!"GET".equalsIgnoreCase(exchange.getRequestMethod())) {
                sendJson(exchange, 405, JsonUtil.message("error", "Method not allowed"));
                return;
            }
            sendJson(exchange, 200, JsonUtil.categoriesToJson(BookCatalog.getCategories()));
        }
    }

    private static void sendJson(HttpExchange exchange, int status, String body) throws IOException {
        byte[] bytes = body.getBytes(StandardCharsets.UTF_8);
        Headers headers = exchange.getResponseHeaders();
        headers.set("Content-Type", "application/json; charset=UTF-8");
        headers.set("Access-Control-Allow-Origin", "*");
        exchange.sendResponseHeaders(status, bytes.length);
        try (OutputStream os = exchange.getResponseBody()) {
            os.write(bytes);
        }
    }
}
