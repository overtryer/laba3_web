function getRole() { return localStorage.getItem('role'); }
function isAuthenticated() { return !!getRole(); }
function isAdmin() { return getRole() === 'ROLE_ADMIN'; }

function getCsrfToken() {
    const match = document.cookie.match(new RegExp('(^| )XSRF-TOKEN=([^;]+)'));
    if (match) return decodeURIComponent(match[2]);
    return null;
}

function updateNav() {
    const nav = document.querySelector('nav');
    if (!nav) return;

    let authArea = document.getElementById('auth-area');
    if (!authArea) {
        authArea = document.createElement('div');
        authArea.id = 'auth-area';
        authArea.style.marginLeft = 'auto';
        authArea.style.display = 'flex';
        authArea.style.gap = '10px';
        authArea.style.alignItems = 'center';
        nav.appendChild(authArea);
    }

    if (isAuthenticated()) {
        authArea.innerHTML = `
            <span>${isAdmin() ? '👑 Админ' : '👤 Пользователь'}</span>
            <button onclick="logout()" class="btn-danger" style="padding: 5px 10px; font-size: 0.9rem; margin: 0;">Выйти</button>
        `;
    } else {
        authArea.innerHTML = `
            <input type="text" id="login-username" placeholder="Логин" style="width: 100px; padding: 5px; margin: 0; height: auto;">
            <input type="password" id="login-password" placeholder="Пароль" style="width: 100px; padding: 5px; margin: 0; height: auto;">
            <button onclick="login()" style="padding: 5px 10px; font-size: 0.9rem; margin: 0;">Войти</button>
        `;
    }
}

async function login() {
    const u = document.getElementById('login-username').value;
    const p = document.getElementById('login-password').value;
    try {
        const res = await fetch('/api/auth/login', {
            method: 'POST',
            headers: {'Content-Type': 'application/json'},
            credentials: 'include',
            body: JSON.stringify({username: u, password: p})
        });
        if (!res.ok) throw new Error('Неверный логин или пароль');

        const data = await res.json();
        localStorage.setItem('role', data.role);

        window.location.reload();
    } catch (e) {
        alert(e.message);
    }
}

async function logout() {
    await fetch('/api/auth/logout', { method: 'POST', credentials: 'include' });
    localStorage.removeItem('role');
    window.location.reload();
}

document.addEventListener('DOMContentLoaded', updateNav);