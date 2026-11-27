document.getElementById('add-game-form').addEventListener('submit', async (e) => {
    e.preventDefault();

    const game = {
        title: document.getElementById('title').value,
        genre: document.getElementById('genre').value,
        price: parseFloat(document.getElementById('price').value),
        description: document.getElementById('description').value
    };

    try {
        const response = await fetch('/api/games', {
            method: 'POST',
            headers: {
                'Content-Type': 'application/json',
                'X-XSRF-TOKEN': getCsrfToken()
            },
            credentials: 'include',
            body: JSON.stringify(game)
        });

        if (response.status === 201) {
            alert('Игра успешно добавлена!');
            window.location.href = 'games.html';
        } else if (response.status === 409) {
            const err = await response.json();
            alert('Ошибка: ' + err.message);
        } else {
            const err = await response.json();
            alert('Ошибка валидации: ' + err.message);
        }
    } catch (error) {
        console.error('Ошибка:', error);
    }
});