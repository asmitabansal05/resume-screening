const API_BASE = 'http://localhost:8088';

// ── TOAST ──────────────────────────────────────────────────
function showToast(message, type = 'success') {
  let toast = document.getElementById('toast');
  if (!toast) {
    toast = document.createElement('div');
    toast.id = 'toast';
    document.body.appendChild(toast);
  }
  toast.className = type;
  toast.innerHTML = `<span>${type === 'success' ? '✅' : '❌'}</span><span>${message}</span>`;
  toast.classList.add('show');
  setTimeout(() => toast.classList.remove('show'), 4000);
}

// ── GENERIC POST ──────────────────────────────────────────
async function postData(endpoint, payload) {
  const btn = document.querySelector('button[type="submit"]');
  if (btn) { btn.disabled = true; btn.textContent = 'Submitting…'; }

  try {
    const res = await fetch(`${API_BASE}${endpoint}`, {
      method: 'POST',
      headers: { 'Content-Type': 'application/json' },
      body: JSON.stringify(payload)
    });

    if (res.ok) {
      showToast('Submitted successfully! ✔', 'success');
      return true;
    } else {
      const errText = await res.text();
      showToast(`Error ${res.status}: ${errText || 'Submission failed'}`, 'error');
      return false;
    }
  } catch (err) {
    showToast(`Network error: ${err.message}`, 'error');
    return false;
  } finally {
    if (btn) { btn.disabled = false; btn.textContent = btn.dataset.label || 'Submit'; }
  }
}

// ── VALIDATION ────────────────────────────────────────────
function validateForm(fields) {
  for (const { id, label, type } of fields) {
    const el = document.getElementById(id);
    if (!el) continue;
    const val = el.value.trim();

    if (!val) {
      showToast(`${label} is required`, 'error');
      el.focus(); return false;
    }
    if (type === 'email' && !/^[^\s@]+@[^\s@]+\.[^\s@]+$/.test(val)) {
      showToast(`Enter a valid email for ${label}`, 'error');
      el.focus(); return false;
    }
    if (type === 'phone' && !/^\d{10}$/.test(val)) {
      showToast(`${label} must be a 10-digit number`, 'error');
      el.focus(); return false;
    }
    if (type === 'number' && isNaN(Number(val))) {
      showToast(`${label} must be a number`, 'error');
      el.focus(); return false;
    }
  }
  return true;
}

// ── ACTIVE NAV ────────────────────────────────────────────
document.addEventListener('DOMContentLoaded', () => {
  const path = location.pathname.split('/').pop() || 'index.html';
  document.querySelectorAll('.nav-links a').forEach(a => {
    if (a.getAttribute('href') === path) a.classList.add('active');
  });
});