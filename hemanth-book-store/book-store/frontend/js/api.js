/** Fetch books from Java backend; fallback to local data if server is offline. */
async function fetchBooks(params = {}) {
  const query = new URLSearchParams();
  if (params.category) query.set("category", params.category);
  if (params.search) query.set("search", params.search);
  if (params.id) query.set("id", params.id);

  const url = `${API_BASE}/books${query.toString() ? "?" + query : ""}`;

  try {
    const res = await fetch(url);
    if (!res.ok) throw new Error("API error");
    return await res.json();
  } catch {
    return filterFallbackBooks(params);
  }
}

async function fetchCategories() {
  try {
    const res = await fetch(`${API_BASE}/categories`);
    if (!res.ok) throw new Error("API error");
    return await res.json();
  } catch {
    const cats = [...new Set(FALLBACK_BOOKS.map((b) => b.category))];
    return cats.sort();
  }
}

function filterFallbackBooks(params) {
  let list = [...FALLBACK_BOOKS];
  if (params.id) {
    const book = list.find((b) => b.id === Number(params.id));
    return book || null;
  }
  if (params.category) {
    list = list.filter((b) => b.category === params.category);
  }
  if (params.search) {
    const q = params.search.toLowerCase();
    list = list.filter(
      (b) =>
        b.title.toLowerCase().includes(q) ||
        b.author.toLowerCase().includes(q)
    );
  }
  return list;
}
