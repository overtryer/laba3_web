function updateCartCount() {
    const cart = JSON.parse(localStorage.getItem('cart') || '[]');
    const count = cart.reduce((sum, item) => sum + item.quantity, 0);
    document.getElementById('cart-count').textContent = count;
}

async function loadGames() {
    const response = await fetch('/api/games');
    const games = await response.json();
    const container = document.getElementById('games-list');
    container.innerHTML = '';

    const addBtn = document.querySelector('a[href="add-game.html"]');
    if (addBtn && !isAdmin()) addBtn.style.display = 'none';

    if (games.length === 0) {
        container.innerHTML = '<p>В магазине пока нет игр.</p>';
        return;
    }

    games.forEach(game => {
        const card = document.createElement('div');
        card.className = 'card';

        const deleteBtnHtml = isAdmin()
            ? `<button class="btn-danger" onclick="deleteGame(${game.id})">Удалить</button>`
            : '';

        card.innerHTML = `
            <div>
                <h3>${game.title}</h3>
                <div class="genre">${game.genre}</div>
                <p>${game.description || 'Описание отсутствует'}</p>
            </div>
            <div>
                <div class="price">${game.price} руб.</div>
                <div style="display: flex; gap: 10px;">
                    <button onclick="addToCart(${game.id}, '${game.title.replace(/'/g, "\\'")}', ${game.price})">В корзину</button>
                    ${deleteBtnHtml}
                </div>
            </div>
        `;
        container.appendChild(card);
    });
}

function addToCart(id, title, price) {
    let cart = JSON.parse(localStorage.getItem('cart') || '[]');
    const existing = cart.find(item => item.id === id);

    if (existing) {
        existing.quantity += 1;
    } else {
        cart.push({ id, title, price, quantity: 1 });
    }

    localStorage.setItem('cart', JSON.stringify(cart));
    updateCartCount();
    alert('Игра добавлена в корзину!');
}

async function deleteGame(id) {
    if (!confirm('Вы уверены, что хотите удалить эту игру из магазина?')) return;

    try {
        const res = await fetch(`/api/games/${id}`, {
            method: 'DELETE',
            headers: { 'X-XSRF-TOKEN': getCsrfToken() },
            credentials: 'include'
        });

        if (res.status === 403) alert('Доступ запрещен! Только администратор может удалять игры.');
        else if (!res.ok) alert('Ошибка при удалении');
        else loadGames();
    } catch (e) {
        console.error(e);
    }
}

updateCartCount();
loadGames();