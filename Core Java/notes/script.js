document.addEventListener('DOMContentLoaded', () => {
    // DOM Elements
    const sidebar = document.getElementById('sidebar');
    const hamburger = document.getElementById('hamburger');
    const sidebarClose = document.getElementById('sidebarClose');
    const sidebarOverlay = document.getElementById('sidebarOverlay');
    const searchInput = document.getElementById('searchInput');
    const themeToggleBtns = [document.getElementById('themeToggle'), document.getElementById('themeToggleMobile')];
    const backToTopBtn = document.getElementById('backToTop');
    const progressFill = document.getElementById('progressFill');
    const progressPct = document.getElementById('progressPct');
    const breadcrumbCurrent = document.getElementById('breadcrumbCurrent');
    
    // Elements to observe for scroll spy and animations
    const sections = document.querySelectorAll('.section');
    const navLinks = document.querySelectorAll('.nav-link');
    const sectionBtns = document.querySelectorAll('.nav-section-btn');

    // 1. Sidebar Toggle (Mobile)
    function toggleSidebar() {
        sidebar.classList.toggle('sidebar-open');
        sidebarOverlay.classList.toggle('show');
    }

    if (hamburger) hamburger.addEventListener('click', toggleSidebar);
    if (sidebarClose) sidebarClose.addEventListener('click', toggleSidebar);
    if (sidebarOverlay) sidebarOverlay.addEventListener('click', toggleSidebar);

    // 2. Section Navigation (Accordion in sidebar)
    sectionBtns.forEach(btn => {
        btn.addEventListener('click', function() {
            // Remove active from all buttons
            sectionBtns.forEach(b => b.classList.remove('active'));
            // Add active to clicked
            this.classList.add('active');
            
            const targetId = this.getAttribute('data-target');
            const targetSub = document.getElementById(targetId);
            
            if (targetSub) {
                // Toggle show class
                const isShowing = targetSub.classList.contains('show');
                
                // Hide all subs first (optional: if you want auto-close others)
                document.querySelectorAll('.nav-sub').forEach(sub => {
                    sub.classList.remove('show');
                });
                
                if (!isShowing) {
                    targetSub.classList.add('show');
                }
            }
        });
    });

    // Handle nav link clicks for mobile sidebar closing
    navLinks.forEach(link => {
        link.addEventListener('click', () => {
            if (window.innerWidth <= 768) {
                toggleSidebar();
            }
        });
    });

    // 3. Scroll Spy (Intersection Observer)
    const observerOptions = {
        root: null,
        rootMargin: '-20% 0px -60% 0px', // Adjust to trigger when section is well in view
        threshold: 0
    };

    const sectionObserver = new IntersectionObserver((entries) => {
        entries.forEach(entry => {
            if (entry.isIntersecting) {
                const currentId = entry.target.getAttribute('id');
                
                // Update breadcrumb
                const h1 = entry.target.querySelector('h1, h2');
                if (h1 && breadcrumbCurrent) {
                    breadcrumbCurrent.textContent = h1.textContent;
                }
                
                // Highlight active nav link
                navLinks.forEach(link => {
                    link.classList.remove('active');
                    if (link.getAttribute('href') === `#${currentId}`) {
                        link.classList.add('active');
                        // Ensure parent section is open
                        const parentSub = link.closest('.nav-sub');
                        if (parentSub && !parentSub.classList.contains('show')) {
                            parentSub.classList.add('show');
                            const parentBtn = document.querySelector(`.nav-section-btn[data-target="${parentSub.id}"]`);
                            if (parentBtn) {
                                sectionBtns.forEach(b => b.classList.remove('active'));
                                parentBtn.classList.add('active');
                            }
                        }
                    }
                });
            }
        });
    }, observerOptions);

    sections.forEach(section => {
        sectionObserver.observe(section);
    });

    // 4. Reading Progress & Back to Top visibility
    window.addEventListener('scroll', () => {
        // Progress Bar
        if (progressFill && progressPct) {
            const scrollTop = window.scrollY;
            const docHeight = document.body.scrollHeight - window.innerHeight;
            const scrollPercent = scrollTop / docHeight;
            const pct = Math.round(scrollPercent * 100);
            
            progressFill.style.width = `${pct}%`;
            progressPct.textContent = `${pct}%`;
        }

        // Back to Top Button
        if (backToTopBtn) {
            if (window.scrollY > 500) {
                backToTopBtn.classList.add('show');
            } else {
                backToTopBtn.classList.remove('show');
            }
        }
    });

    if (backToTopBtn) {
        backToTopBtn.addEventListener('click', () => {
            window.scrollTo({ top: 0, behavior: 'smooth' });
        });
    }

    // 5. Theme Toggle
    function initTheme() {
        const savedTheme = localStorage.getItem('theme');
        const prefersLight = window.matchMedia('(prefers-color-scheme: light)').matches;
        
        if (savedTheme === 'light' || (!savedTheme && prefersLight)) {
            document.body.setAttribute('data-theme', 'light');
            updateThemeIcons('light');
        } else {
            document.body.removeAttribute('data-theme');
            updateThemeIcons('dark');
        }
    }

    function updateThemeIcons(theme) {
        themeToggleBtns.forEach(btn => {
            if (btn) {
                if (theme === 'light') {
                    btn.innerHTML = '🌙<span>Dark Mode</span>';
                } else {
                    btn.innerHTML = '☀️<span>Light Mode</span>';
                }
            }
        });
    }

    function toggleTheme() {
        const currentTheme = document.body.getAttribute('data-theme');
        if (currentTheme === 'light') {
            document.body.removeAttribute('data-theme');
            localStorage.setItem('theme', 'dark');
            updateThemeIcons('dark');
        } else {
            document.body.setAttribute('data-theme', 'light');
            localStorage.setItem('theme', 'light');
            updateThemeIcons('light');
        }
    }

    themeToggleBtns.forEach(btn => {
        if (btn) btn.addEventListener('click', toggleTheme);
    });

    initTheme();

    // 8. Search Filter
    if (searchInput) {
        searchInput.addEventListener('input', function(e) {
            const term = e.target.value.toLowerCase();
            
            document.querySelectorAll('.nav-section').forEach(section => {
                let hasMatch = false;
                const links = section.querySelectorAll('.nav-link');
                const sub = section.querySelector('.nav-sub');
                
                links.forEach(link => {
                    const text = link.textContent.toLowerCase();
                    if (text.includes(term)) {
                        link.style.display = 'block';
                        hasMatch = true;
                    } else {
                        link.style.display = 'none';
                    }
                });
                
                if (hasMatch || term === '') {
                    section.style.display = 'block';
                    if (term !== '' && sub) {
                        sub.classList.add('show');
                    }
                } else {
                    section.style.display = 'none';
                }
            });
        });
    }

    // Smooth anchor scrolling adjustment for mobile header
    document.querySelectorAll('a[href^="#"]').forEach(anchor => {
        anchor.addEventListener('click', function (e) {
            e.preventDefault();
            const targetId = this.getAttribute('href');
            if (targetId === '#') return;
            
            const targetElement = document.querySelector(targetId);
            if (targetElement) {
                const headerOffset = window.innerWidth <= 768 ? 70 : 20; // 60px header + 10px padding on mobile
                const elementPosition = targetElement.getBoundingClientRect().top;
                const offsetPosition = elementPosition + window.pageYOffset - headerOffset;

                window.scrollTo({
                    top: offsetPosition,
                    behavior: "smooth"
                });
            }
        });
    });
});

// 7. Copy Code Function (Global scope for onclick attributes)
window.copyCode = function(button) {
    const codeBlock = button.parentElement.nextElementSibling;
    const codeText = codeBlock.innerText;
    
    navigator.clipboard.writeText(codeText).then(() => {
        const originalText = button.innerHTML;
        button.innerHTML = 'Copied! ✓';
        button.style.color = 'var(--success)';
        button.style.borderColor = 'var(--success)';
        
        setTimeout(() => {
            button.innerHTML = originalText;
            button.style.color = '';
            button.style.borderColor = '';
        }, 2000);
    }).catch(err => {
        console.error('Failed to copy text: ', err);
    });
};

// 9. Accordion Toggle
window.toggleAccordion = function(button) {
    const content = button.nextElementSibling;
    const icon = button.querySelector('.acc-icon');
    
    // Close other accordions in the same parent (optional)
    const parent = button.closest('.accordion');
    if (parent) {
        parent.querySelectorAll('.accordion-content').forEach(item => {
            if (item !== content && item.classList.contains('open')) {
                item.classList.remove('open');
                const otherIcon = item.previousElementSibling.querySelector('.acc-icon');
                if (otherIcon) otherIcon.textContent = '+';
            }
        });
    }
    
    // Toggle current
    if (content.classList.contains('open')) {
        content.classList.remove('open');
        if (icon) icon.textContent = '+';
    } else {
        content.classList.add('open');
        if (icon) icon.textContent = '−';
    }
};
