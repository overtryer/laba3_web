async function loadOrders() {
    const container = document.getElementById('orders-list');

    if (!isAuthenticated()) {
        container.innerHTML = '<p>Пожалуйста, войдите в систему, чтобы увидеть ваши заказы.</p>';
        return;
    }

    try {
        const response = await fetch('/api/orders', {
            credentials: 'include'
        });

        if (response.status === 401 || response.status === 403) {
            container.innerHTML = '<p>Доступ запрещен. Войдите заново.</p>';
            return;
        }

        if (!response.ok) {
            container.innerHTML = '<p style="color:#cf6679;">Ошибка сервера при загрузке заказов.</p>';
            return;
        }

        const orders = await response.json();
        container.innerHTML = '';

        if (orders.length === 0) {
            container.innerHTML = '<p>У вас пока нет заказов.</p>';
            return;
        }

        orders.sort((a, b) => new Date(b.createdAt) - new Date(a.createdAt));

        orders.forEach(order => {
            const div = document.createElement('div');
            div.className = 'order-box';

            const items = order.items || [];
            let itemsHtml = items.map(item =>
                `<li>${item.title} — ${item.quantity} шт. по ${item.price} руб.</li>`
            ).join('');

            div.innerHTML = `
            <div style="display: flex; justify-content: space-between; margin-bottom: 1rem;">
                <h3>Заказ №${order.id}</h3>
                <span style="color: #888;">${new Date(order.createdAt).toLocaleString()}</span>
            </div>
            <ul style="margin-left: 20px; margin-bottom: 1rem;">
                ${itemsHtml || '<li>Нет товаров</li>'}
            </ul>
            <div class="price" style="font-size: 1.2rem;">Итого: ${order.totalPrice} руб.</div>
        `;
            container.appendChild(div);
        });
    } catch (error) {
        console.error('Ошибка JS при загрузке заказов:', error);
        container.innerHTML = '<p style="color: #cf6679;">Ошибка обработки данных.</p>';
    }
}

loadOrders();