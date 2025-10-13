const API_BASE = '/api/journal';

// Load entries on page load
document.addEventListener('DOMContentLoaded', loadAllEntries);

// Handle form submission
const entryForm = document.getElementById('entryForm');
if (entryForm) {
    entryForm.addEventListener('submit', async function(e) {
        e.preventDefault();

        const formData = new FormData(e.target);
        const entry = {
            title: formData.get('title'),
            content: formData.get('content'),
            mood: formData.get('mood'),
            weather: formData.get('weather')
        };

        try {
            const response = await fetch(API_BASE, {
                method: 'POST',
                headers: {
                    'Content-Type': 'application/json',
                },
                body: JSON.stringify(entry)
            });

            const result = await response.json();
            showResponse(result);

            if (response.ok) {
                e.target.reset();
                loadAllEntries();
            }
        } catch (error) {
            showResponse({ error: error.message });
        }
    });
}

async function loadAllEntries() {
    try {
        const response = await fetch(API_BASE);
        const result = await response.json();
        displayEntries(result.data || []);
        showResponse(result);
    } catch (error) {
        showResponse({ error: error.message });
    }
}

async function searchEntries() {
    const title = document.getElementById('searchTitle').value;
    const mood = document.getElementById('searchMood').value;

    try {
        let url = API_BASE;
        if (title) {
            url += `/search/title?title=${encodeURIComponent(title)}`;
        } else if (mood) {
            url += `/search/mood?mood=${encodeURIComponent(mood)}`;
        }

        const response = await fetch(url);
        const result = await response.json();
        displayEntries(result.data || []);
        showResponse(result);
    } catch (error) {
        showResponse({ error: error.message });
    }
}

async function deleteEntry(id) {
    if (!confirm('Are you sure you want to delete this entry?')) {
        return;
    }

    try {
        const response = await fetch(`${API_BASE}/${id}`, {
            method: 'DELETE'
        });

        const result = await response.json();
        showResponse(result);

        if (response.ok) {
            loadAllEntries();
        }
    } catch (error) {
        showResponse({ error: error.message });
    }
}

function displayEntries(entries) {
    const container = document.getElementById('entriesList');

    if (!container) return;

    if (entries.length === 0) {
        container.innerHTML = '<p>No entries found.</p>';
        return;
    }

    container.innerHTML = entries.map(entry => `
        <div class="entry-item">
            <div class="entry-title">${escapeHtml(entry.title)}</div>
            <div class="entry-meta">
                📅 ${formatDate(entry.date)} | 
                😊 ${entry.mood || 'N/A'} | 
                🌤️ ${entry.weather || 'N/A'}
            </div>
            <div class="entry-content">${escapeHtml(entry.content)}</div>
            <button class="delete" onclick="deleteEntry('${entry.id}')">Delete</button>
        </div>
    `).join('');
}

function showResponse(data) {
    const responseDiv = document.getElementById('response');
    if (!responseDiv) return;
    responseDiv.textContent = JSON.stringify(data, null, 2);
    responseDiv.style.display = 'block';
}

function formatDate(iso) {
    if (!iso) return 'N/A';
    try {
        return new Date(iso).toLocaleDateString();
    } catch (e) {
        return iso;
    }
}

function escapeHtml(str) {
    if (!str) return '';
    return str.replace(/[&<>"'`]/g, function (s) {
        return ({
            '&': '&amp;',
            '<': '&lt;',
            '>': '&gt;',
            '"': '&quot;',
            "'": '&#39;',
            '`': '&#96;'
        })[s];
    });
}
