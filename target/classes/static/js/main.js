/**
 * main.js  –  Portfolio Interactive Behaviors
 *
 * Features:
 *  1. Dark / light mode toggle (persisted in localStorage)
 *  2. Navbar scroll effect (shadow on scroll)
 *  3. Active nav link highlight on scroll (Intersection Observer)
 *  4. Hamburger menu toggle (mobile)
 *  5. Project alert on "View Details" click
 *  6. Contact button confirmation message
 *  7. Skill badge entrance animation on scroll
 */

/* ── 1. Dark / Light Mode ────────────────────────────── */

const themeBtn = document.getElementById('themeBtn');

function applyTheme(dark) {
    if (dark) {
        document.body.classList.add('dark');
        themeBtn.textContent = '☀️';
    } else {
        document.body.classList.remove('dark');
        themeBtn.textContent = '🌙';
    }
}

// Restore saved preference
const savedDark = localStorage.getItem('darkMode') === 'true';
applyTheme(savedDark);

themeBtn.addEventListener('click', () => {
    const isDark = document.body.classList.contains('dark');
    applyTheme(!isDark);
    localStorage.setItem('darkMode', String(!isDark));
});

/* ── 2. Navbar scroll shadow ─────────────────────────── */

const navbar = document.getElementById('navbar');

window.addEventListener('scroll', () => {
    navbar.classList.toggle('scrolled', window.scrollY > 20);
}, { passive: true });

/* ── 3. Active nav link on scroll ────────────────────── */

const sections   = document.querySelectorAll('section[id]');
const navLinks   = document.querySelectorAll('.nav-link');

const sectionObserver = new IntersectionObserver(
    (entries) => {
        entries.forEach(entry => {
            if (entry.isIntersecting) {
                const id = entry.target.getAttribute('id');
                navLinks.forEach(link => {
                    link.classList.toggle(
                        'active',
                        link.getAttribute('href') === '#' + id
                    );
                });
            }
        });
    },
    { rootMargin: '-40% 0px -55% 0px' }
);

sections.forEach(section => sectionObserver.observe(section));

/* ── 4. Hamburger menu ───────────────────────────────── */

const hamburger  = document.getElementById('hamburger');
const navLinksEl = document.getElementById('navLinks');

hamburger.addEventListener('click', () => {
    const open = navLinksEl.classList.toggle('open');
    hamburger.setAttribute('aria-expanded', open);
    // Animate hamburger to X
    const spans = hamburger.querySelectorAll('span');
    if (open) {
        spans[0].style.transform = 'translateY(7px) rotate(45deg)';
        spans[1].style.opacity   = '0';
        spans[2].style.transform = 'translateY(-7px) rotate(-45deg)';
    } else {
        spans.forEach(s => { s.style.transform = ''; s.style.opacity = ''; });
    }
});

// Close menu when a nav link is clicked (mobile)
navLinksEl.querySelectorAll('a').forEach(link => {
    link.addEventListener('click', () => {
        navLinksEl.classList.remove('open');
        hamburger.querySelectorAll('span').forEach(s => {
            s.style.transform = '';
            s.style.opacity   = '';
        });
    });
});

/* ── 5. Project details alert ────────────────────────── */

/**
 * Called by each project card's "View Details" button.
 * @param {HTMLButtonElement} btn  – the clicked button element
 */
function showProjectAlert(btn) {               // global so Thymeleaf onclick can reach it
    const title = btn.getAttribute('data-title') || 'this project';
    alert(`📂 "${title}"\n\nFull case study coming soon! Stay tuned. 🚀`);
}

/* ── 6. Contact confirmation ─────────────────────────── */

/**
 * Called by the "Send a Message" button in the contact section.
 */
function handleContact() {                    // global so Thymeleaf onclick can reach it
    const btn     = document.getElementById('contactBtn');
    const confirm = document.getElementById('contactConfirm');

    // Disable button to prevent multiple clicks
    btn.disabled = true;
    btn.textContent = 'Sending… ⏳';

    setTimeout(() => {
        btn.textContent = 'Message Sent! ✅';
        confirm.style.display = 'inline-block';
    }, 1200);
}

/* ── 7. Skill badge entrance animation ───────────────── */

const skillBadges = document.querySelectorAll('.skill-badge');

const badgeObserver = new IntersectionObserver(
    (entries) => {
        entries.forEach((entry, i) => {
            if (entry.isIntersecting) {
                // Staggered slide-in
                entry.target.style.animationDelay = `${i * 60}ms`;
                entry.target.classList.add('badge-visible');
                badgeObserver.unobserve(entry.target);
            }
        });
    },
    { threshold: 0.1 }
);

// Inject keyframe via JS so CSS file stays clean
const styleSheet = document.createElement('style');
styleSheet.textContent = `
    .skill-badge {
        opacity: 0;
        transform: translateY(16px);
    }
    .skill-badge.badge-visible {
        animation: badgeIn .5s ease forwards;
    }
    @keyframes badgeIn {
        to { opacity: 1; transform: translateY(0); }
    }
`;
document.head.appendChild(styleSheet);

skillBadges.forEach(badge => badgeObserver.observe(badge));
