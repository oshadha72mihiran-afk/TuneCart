<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>🎵 Welcome to TuneKart</title>
    <link href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.0.0-beta3/css/all.min.css" rel="stylesheet">
    <link rel="stylesheet" type="text/css" href="Styles/home.css">
</head>
<body>
<!-- ✅ Navbar -->
<div class="navbar">
    <div class="logo">
        <i class="fas fa-music"></i>
        TuneKart
    </div>
    <div class="nav-links">
        <a href="home.jsp"><i class="fas fa-home"></i> Home</a>
        <a href="songs"><i class="fas fa-music"></i> All Songs</a>
        
        <a href="profile"><i class="fas fa-user"></i> My Songs</a>
        <a href="logout"><i class="fas fa-sign-out-alt"></i> Logout</a>
    </div>
</div>

<!-- ✅ Welcome Message -->
<%
    String email = (String) session.getAttribute("userEmail");
    if (email == null) {
        response.sendRedirect("login.jsp");
    }
%>
<div class="welcome-section">
    <h1>Welcome to TuneKart 🎵</h1>
    <p>Discover, share, and enjoy the best music collection</p>
    <div class="user-info">
        <i class="fas fa-user-circle"></i> Logged in as <%= email %>
    </div>
</div>

<!-- ✅ Auto Slider -->
<div class="slider-container">
    <div class="slider" id="slider">
        <div class="slide">
            <img src="images/slide2.webp" alt="Featured Music">
            <div class="slide-content">
                <h3>New Releases This Week</h3>
                <p>Check out the hottest new tracks from your favorite artists</p>
                <button class="slider-btn">Explore Now</button>
            </div>
        </div>
        <div class="slide">
            <img src="images/slide3.webp" alt="Featured Artist">
            <div class="slide-content">
                <h3>Featured Artist: Electronic Dreams</h3>
                <p>Dive into the immersive world of electronic music</p>
                <button class="slider-btn">Listen Now</button>
            </div>
        </div>
        <div class="slide">
            <img src="images/slide1.jpg" alt="Music Festival">
            <div class="slide-content">
                <h3>Summer Music Festival 2024</h3>
                <p>Get your tickets before they sell out!</p>
                <button class="slider-btn">Get Tickets</button>
            </div>
        </div>
    </div>
    <div class="slider-controls" id="slider-controls"></div>
</div>

<!-- ✅ Album Gallery -->
<h2 class="section-title">Featured Albums</h2>
<div class="music-gallery">
    <div class="album-card">
        <img src="images/hq720.jpg" alt="Album 1">
        <div class="album-overlay">
            <div class="play-btn">
                <i class="fas fa-play"></i>
            </div>
        </div>
        <div class="album-info">
            <h3>Symphonic Dreams</h3>
            <p>Classical Fusion</p>
        </div>
    </div>
    <div class="album-card">
        <img src="images/hqdefault.jpg" alt="Album 2">
        <div class="album-overlay">
            <div class="play-btn">
                <i class="fas fa-play"></i>
            </div>
        </div>
        <div class="album-info">
            <h3>Urban Beats</h3>
            <p>Hip-Hop Collection</p>
        </div>
    </div>
    <div class="album-card">
        <img src="images/images.jpeg" alt="Album 3">
        <div class="album-overlay">
            <div class="play-btn">
                <i class="fas fa-play"></i>
            </div>
        </div>
        <div class="album-info">
            <h3>Acoustic Journey</h3>
            <p>Folk & Acoustic</p>
        </div>
    </div>
    <div class="album-card">
        <img src="images/images2.jpg" alt="Album 4">
        <div class="album-overlay">
            <div class="play-btn">
                <i class="fas fa-play"></i>
            </div>
        </div>
        <div class="album-info">
            <h3>Electronic Fusion</h3>
            <p>EDM Hits</p>
        </div>
    </div>
</div>

<!-- ✅ Footer -->
<footer>
    <div class="footer-content">
        <div class="footer-section">
            <h3>About TuneKart</h3>
            <p>A modern platform for music lovers to discover, share and enjoy their favorite music.</p>
            <div class="social-icons">
                <a href="#"><i class="fab fa-facebook-f"></i></a>
                <a href="#"><i class="fab fa-twitter"></i></a>
                <a href="#"><i class="fab fa-instagram"></i></a>
                <a href="#"><i class="fab fa-youtube"></i></a>
            </div>
        </div>
        <div class="footer-section">
            <h3>Quick Links</h3>
            <ul class="footer-links">
                <li><a href="#">Home</a></li>
                <li><a href="#">Browse Music</a></li>
                <li><a href="#">Top Charts</a></li>
                <li><a href="#">New Releases</a></li>
            </ul>
        </div>
        <div class="footer-section">
            <h3>Help & Support</h3>
            <ul class="footer-links">
                <li><a href="#">FAQs</a></li>
                <li><a href="#">Contact Us</a></li>
                <li><a href="#">Privacy Policy</a></li>
                <li><a href="#">Terms of Service</a></li>
            </ul>
        </div>
    </div>
    <div class="copyright">
        <p>&copy; 2024 TuneKart. All rights reserved.</p>
    </div>
</footer>

<script>
    // Auto Slider Functionality
    document.addEventListener('DOMContentLoaded', function() {
        const slider = document.getElementById('slider');
        const slides = document.querySelectorAll('.slide');
        const sliderControls = document.getElementById('slider-controls');
        let currentSlide = 0;
        const slideCount = slides.length;
        
        // Create slider dots
        for (let i = 0; i < slideCount; i++) {
            const dot = document.createElement('div');
            dot.classList.add('slider-dot');
            if (i === 0) dot.classList.add('active');
            dot.addEventListener('click', () => {
                goToSlide(i);
                resetTimer();
            });
            sliderControls.appendChild(dot);
        }
        
        // Function to move to a specific slide
        function goToSlide(slideIndex) {
            if (slideIndex >= slideCount) slideIndex = 0;
            if (slideIndex < 0) slideIndex = slideCount - 1;
            
            slider.style.transform = `translateX(-${slideIndex * 100}%)`;
            
            // Update dots
            document.querySelectorAll('.slider-dot').forEach((dot, index) => {
                dot.classList.toggle('active', index === slideIndex);
            });
            
            currentSlide = slideIndex;
        }
        
        // Auto slide
        let slideInterval = setInterval(nextSlide, 5000);
        
        function nextSlide() {
            goToSlide(currentSlide + 1);
        }
        
        function resetTimer() {
            clearInterval(slideInterval);
            slideInterval = setInterval(nextSlide, 5000);
        }
        
        // Pause slider on hover
        slider.addEventListener('mouseenter', () => {
            clearInterval(slideInterval);
        });
        
        slider.addEventListener('mouseleave', () => {
            resetTimer();
        });
    });
</script>
</body>
</html>