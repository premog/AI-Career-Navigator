/* ============================================
   AI Career Navigator — Client-side JS
   ============================================ */

document.addEventListener('DOMContentLoaded', function () {
    initFileUpload();
    initProgressRing();
    initRoadmapAccordion();
});

/* --- File Upload --- */
function initFileUpload() {
    const dropZone = document.getElementById('dropZone');
    const fileInput = document.getElementById('resumeInput');
    const dropContent = document.getElementById('dropContent');
    const fileSelected = document.getElementById('fileSelected');
    const fileName = document.getElementById('fileName');

    if (!dropZone || !fileInput) return;

    ['dragenter', 'dragover'].forEach(evt =>
        dropZone.addEventListener(evt, e => { e.preventDefault(); dropZone.classList.add('drag-over'); })
    );
    ['dragleave', 'drop'].forEach(evt =>
        dropZone.addEventListener(evt, e => { e.preventDefault(); dropZone.classList.remove('drag-over'); })
    );

    dropZone.addEventListener('drop', e => {
        if (e.dataTransfer.files.length) {
            fileInput.files = e.dataTransfer.files;
            showSelectedFile(e.dataTransfer.files[0].name);
        }
    });

    fileInput.addEventListener('change', () => {
        if (fileInput.files.length) showSelectedFile(fileInput.files[0].name);
    });

    function showSelectedFile(name) {
        dropContent.style.display = 'none';
        fileSelected.style.display = 'flex';
        fileName.textContent = name;
    }
}

/* --- Progress Ring Animation --- */
function initProgressRing() {
    const ring = document.querySelector('.progress-ring-fill');
    if (!ring) return;

    // Inject SVG gradient
    const svg = ring.closest('svg');
    const defs = document.createElementNS('http://www.w3.org/2000/svg', 'defs');
    defs.innerHTML = `
        <linearGradient id="progressGradient" x1="0%" y1="0%" x2="100%" y2="0%">
            <stop offset="0%" stop-color="#7c5cfc"/>
            <stop offset="50%" stop-color="#00d4aa"/>
            <stop offset="100%" stop-color="#ff6b9d"/>
        </linearGradient>
    `;
    svg.insertBefore(defs, svg.firstChild);

    const percent = parseInt(ring.getAttribute('data-percent') || '0');
    const circumference = 2 * Math.PI * 85; // r=85
    const offset = circumference - (percent / 100) * circumference;

    // Animate after a short delay
    setTimeout(() => {
        ring.style.strokeDashoffset = offset;
    }, 300);

    // Animate the number
    const numberEl = document.querySelector('.progress-number');
    if (numberEl) animateNumber(numberEl, 0, percent, 1200);
}

function animateNumber(el, start, end, duration) {
    const range = end - start;
    const startTime = performance.now();
    function step(currentTime) {
        const elapsed = currentTime - startTime;
        const progress = Math.min(elapsed / duration, 1);
        const eased = 1 - Math.pow(1 - progress, 3); // ease-out cubic
        el.textContent = Math.round(start + range * eased);
        if (progress < 1) requestAnimationFrame(step);
    }
    requestAnimationFrame(step);
}

/* --- Roadmap Accordion --- */
function initRoadmapAccordion() {
    // Open the first week by default
    const first = document.querySelector('.roadmap-week');
    if (first) first.classList.add('open');
}

function toggleWeek(header) {
    const week = header.closest('.roadmap-week');
    week.classList.toggle('open');
}
