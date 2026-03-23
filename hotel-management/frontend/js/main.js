// ─── Date Display ────────────────────────────────────────────
const el = document.getElementById('currentDate');
if (el) {
    const now = new Date();
    el.textContent = now.toLocaleDateString('en-IN', {
        weekday: 'long', year: 'numeric', month: 'long', day: 'numeric'
    });
}

// ─── Room Tile Tooltips ───────────────────────────────────────
document.querySelectorAll('.room-tile').forEach(tile => {
    tile.addEventListener('click', () => {
        const info = tile.getAttribute('title');
        if (info) {
            const toast = document.createElement('div');
            toast.textContent = info;
            toast.style.cssText = `
                position:fixed; bottom:24px; left:50%; transform:translateX(-50%);
                background:#22222e; color:#e8c97a; border:1px solid rgba(201,168,76,0.3);
                padding:10px 20px; border-radius:8px; font-size:0.85rem;
                z-index:9999; animation: fadeIn 0.3s ease;
            `;
            document.body.appendChild(toast);
            setTimeout(() => toast.remove(), 2500);
        }
    });
});

// ─── Animate stat cards on load ───────────────────────────────
window.addEventListener('DOMContentLoaded', () => {
    const cards = document.querySelectorAll('.stat-card');
    cards.forEach((card, i) => {
        card.style.opacity = '0';
        card.style.transform = 'translateY(16px)';
        setTimeout(() => {
            card.style.transition = 'opacity 0.4s ease, transform 0.4s ease';
            card.style.opacity = '1';
            card.style.transform = 'translateY(0)';
        }, 80 * i);
    });
});
