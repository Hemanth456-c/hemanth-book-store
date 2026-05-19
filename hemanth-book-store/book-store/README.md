# LitShelf — Digital Bookstore

A simple college-level digital bookstore using **HTML**, **CSS**, **JavaScript**, and **Java**. No database — books live in memory on the server (with a JS fallback if the API is offline).

## Project idea

**LitShelf** is a campus-style online book shop where students browse titles, filter by category, add items to a cart, and place a demo order. The design uses a warm literary palette: deep teal, coral accents, and cream backgrounds.

## Structure

```
book-store/
├── frontend/          # Static web UI
│   ├── index.html     # Home + featured books
│   ├── catalog.html   # Search & filter
│   ├── cart.html      # Cart & demo checkout
│   ├── about.html     # Project info
│   ├── css/style.css
│   └── js/
├── backend/           # Java HTTP API
│   └── src/main/java/com/litshelf/
└── README.md
```

## Requirements

- **Java 11+** (JDK)
- **Maven** (optional, for easy build) — or compile manually
- A modern browser
- Any simple static file server for the frontend (or open HTML files directly; API calls need the Java server for live data)

## How to run

### 1. Start the Java API

```bash
cd backend
mvn compile exec:java
```

Or without Maven:

```bash
cd backend/src/main/java
javac com/litshelf/*.java
java com.litshelf.Server
```

The API runs at **http://localhost:8080**

| Endpoint | Description |
|----------|-------------|
| `GET /api/books` | All books |
| `GET /api/books?category=Fiction` | Filter by category |
| `GET /api/books?search=habits` | Search title/author |
| `GET /api/books?id=1` | Single book |
| `GET /api/categories` | Category list |
| `GET /api/health` | Health check |

### 2. Open the frontend

**Option A — Live Server (recommended)**  
Open the `frontend` folder in VS Code and use “Live Server”, or:

```bash
cd frontend
npx --yes serve .
```

Then visit **http://localhost:3000** (or the port shown).

**Option B — Direct files**  
Open `frontend/index.html` in your browser. The site still works using built-in fallback book data if the Java server is not running.

> For full integration (frontend calling the API), start the Java server first. Browsers may block `file://` → `http://` requests; use a local server when testing the API.

## Features (for viva / report)

- Responsive layout with custom theme
- Featured books on home page
- Catalog search and category filter
- Cart in `localStorage`
- Demo checkout (alert only)
- Java `HttpServer` REST API, in-memory catalog
- CORS enabled for local development
- No SQL, no ORM, no external dependencies in Java

## Color palette

| Role | Color |
|------|-------|
| Primary | `#1a535c` (teal) |
| Accent | `#ff6b6b` (coral) |
| Background | `#f7f3e9` (cream) |
| Highlight | `#f4a261` (gold) |

## License

Educational use — free to modify for your college submission.
