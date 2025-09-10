// Dummy restaurant data
const restaurants = Array.from({ length: 20 }, (_, i) => ({
  id: i + 1,
  name: `Restaurant ${i + 1}`,
  desc: 'Delicious food, cozy ambiance, and quick delivery.',
  eta: `${25 + (i % 10)} min`,
  rating: (4 + Math.random()).toFixed(1),
  image: `https://source.unsplash.com/400x300/?restaurant,food,meal&sig=${i}`
}));

const restaurantList = document.getElementById('restaurant-list');

function renderRestaurants() {
  restaurantList.innerHTML = '';
  restaurants.forEach(r => {
    const card = document.createElement('div');
    card.className = 'restaurant-card';
    card.tabIndex = 0;
    card.innerHTML = `
      <img class="restaurant-image" src="${r.image}" alt="${r.name}">
      <div class="restaurant-info">
        <div class="restaurant-name">${r.name}</div>
        <div class="restaurant-desc">${r.desc}</div>
        <div class="restaurant-meta">
          <span class="eta">${r.eta}</span>
          <span class="rating">⭐ ${r.rating}</span>
        </div>
      </div>
    `;
    card.addEventListener('click', () => {
      card.style.transition = 'transform 0.2s';
      card.style.transform = 'scale(0.97)';
      setTimeout(() => {
        localStorage.setItem('selectedRestaurant', r.name);
        window.location.href = 'menu.html';
      }, 180);
    });
    restaurantList.appendChild(card);
  });
}

renderRestaurants();

// Hamburger/mobile menu logic
const hamburger = document.getElementById('hamburger-menu');
const mobileMenu = document.getElementById('mobile-menu');
let mobileMenuOpen = false;

hamburger && hamburger.addEventListener('click', () => {
  mobileMenuOpen = !mobileMenuOpen;
  mobileMenu.style.display = mobileMenuOpen ? 'flex' : 'none';
});

// Close mobile menu on outside click
window.addEventListener('click', (e) => {
  if (mobileMenuOpen && !mobileMenu.contains(e.target) && !hamburger.contains(e.target)) {
    mobileMenu.style.display = 'none';
    mobileMenuOpen = false;
  }
});

// Prevent window click from closing menu when clicking inside
mobileMenu && mobileMenu.addEventListener('click', e => e.stopPropagation());
