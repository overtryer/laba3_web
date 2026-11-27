function renderCart() {
    let cart = JSON.parse(localStorage.getItem('cart') || '[]');
    const container = document.getElementById('cart-list');
    container.innerHTML = '';
    let total = 0;

    if (cart.length === 0) {
        container.innerHTML = '<p>Корзина пуста. <a href="games.html" style="color:#bb86fc;">Перейти к играм</a></p>';
        document.getElementById('checkout-btn').style.display = 'none';
        document.getElementById('total-price').textContent = '';
        return;
    }

    cart.forEach((item, index) => {
        const itemTotal = item.price * item.quantity;
        total += itemTotal;

        const div = document.createElement('div');
        div.className = 'cart-item';
        div.innerHTML = `
            <div>
                <h3>${item.title}</h3>
                <p>${item.price} руб. x ${item.quantity} шт.</p>
            </div>
            <div style="display: flex; align-items: center; gap: 15px;">
                <span class="price">${itemTotal} руб.</span>
                <button class="btn-danger" onclick="removeFromCart(${index})">Удалить</button>
            </div>
        `;
        container.appendChild(div);
    });

    document.getElementById('total-price').textContent = `Итого: ${total.toFixed(2)} руб.`;
}

function removeFromCart(index) {
    let cart = JSON.parse(localStorage.getItem('cart') || '[]');
    cart.splice(index, 1);
    localStorage.setItem('cart', JSON.stringify(cart));
    renderCart();
}

async function checkout() {
    if (!isAuthenticated()) {
        alert('Пожалуйста, войдите в систему, чтобы оформить заказ.');
        return;
    }

    let cart = JSON.parse(localStorage.getItem('cart') || '[]');
    if (cart.length === 0) return;

    const orderRequest = {
        items: cart.map(item => ({ gameId: item.id, quantity: item.quantity }))
    };

    try {
        const response = await fetch('/api/orders', {
            method: 'POST',
            headers: {
                'Content-Type': 'application/json',
                'X-XSRF-TOKEN': getCsrfToken()
            },
            credentials: 'include',
            body: JSON.stringify(orderRequest)
        });

        if (response.status === 201) {
            alert('Заказ успешно оформлен!');
            localStorage.removeItem('cart');
            window.location.href = 'orders.html';
        } else if (response.status === 401) {
            alert('Сессия истекла, войдите заново.');
            logout();
        } else {
            const err = await response.json();
            alert('Ошибка: ' + err.message);
        }
    } catch (error) {
        console.error('Ошибка при заказе:', error);
    }
}

renderCart();