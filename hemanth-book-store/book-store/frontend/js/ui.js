function renderBookCard(book) {
  const card = document.createElement("article");
  card.className = "book-card";
  card.innerHTML = `
    <div class="book-cover">${book.cover}</div>
    <h3>${escapeHtml(book.title)}</h3>
    <p class="author">by ${escapeHtml(book.author)}</p>
    <span class="category">${escapeHtml(book.category)}</span>
    <p class="desc">${escapeHtml(book.description)}</p>
    <p class="price">${formatPrice(book.price)}</p>
    <button type="button" class="btn btn-primary add-cart-btn">Add to Cart</button>
  `;
  card.querySelector(".add-cart-btn").addEventListener("click", () => addToCart(book));
  return card;
}

function escapeHtml(text) {
  const div = document.createElement("div");
  div.textContent = text;
  return div.innerHTML;
}

function renderBooksGrid(container, books) {
  container.innerHTML = "";
  if (!books || books.length === 0) {
    container.innerHTML = '<p class="loading">No books found.</p>';
    return;
  }
  const grid = document.createElement("div");
  grid.className = "book-grid";
  books.forEach((book) => grid.appendChild(renderBookCard(book)));
  container.appendChild(grid);
}
