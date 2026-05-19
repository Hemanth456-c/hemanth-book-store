package com.litshelf;

import java.util.List;

public final class JsonUtil {

    private JsonUtil() {}

    public static String escape(String s) {
        if (s == null) return "";
        return s.replace("\\", "\\\\")
                .replace("\"", "\\\"")
                .replace("\n", "\\n")
                .replace("\r", "\\r");
    }

    public static String bookToJson(Book b) {
        return String.format(
            "{\"id\":%d,\"title\":\"%s\",\"author\":\"%s\",\"category\":\"%s\"," +
            "\"price\":%.2f,\"cover\":\"%s\",\"description\":\"%s\",\"featured\":%s}",
            b.getId(), escape(b.getTitle()), escape(b.getAuthor()), escape(b.getCategory()),
            b.getPrice(), escape(b.getCover()), escape(b.getDescription()), b.isFeatured()
        );
    }

    public static String booksToJson(List<Book> books) {
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < books.size(); i++) {
            if (i > 0) sb.append(",");
            sb.append(bookToJson(books.get(i)));
        }
        sb.append("]");
        return sb.toString();
    }

    public static String categoriesToJson(List<String> categories) {
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < categories.size(); i++) {
            if (i > 0) sb.append(",");
            sb.append("\"").append(escape(categories.get(i))).append("\"");
        }
        sb.append("]");
        return sb.toString();
    }

    public static String message(String key, String value) {
        return String.format("{\"%s\":\"%s\"}", key, escape(value));
    }
}
