<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%
    // Get userId from session
    Integer userId = (Integer) session.getAttribute("userId");
%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Submit Feedback</title>
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.0.0/css/all.min.css">
    <link rel="stylesheet" type="text/css" href="Styles/OmiForms.css">
    <script type="text/javascript" src="Styles/OmiForms.js"></script>
    <style>
        /* Floating headphones animation */
        .music-icon {
            font-size: 3rem;
            color: #8e44ad;
            margin-bottom: 15px;
            animation: float 3s ease-in-out infinite;
        }
        
        @keyframes float {
            0%, 100% { transform: translateY(0); }
            50% { transform: translateY(-10px); }
        }
        
        /* Subtitle style */
        .subtitle {
            color: #666;
            font-size: 16px;
            margin-top: 5px;
            margin-bottom: 20px;
        }
        
        /* Add this new style for the side-by-side fields */
        .form-row {
            display: flex;
            gap: 20px;
        }
        
        .form-row .form-group {
            flex: 1;
        }
        
        @media (max-width: 768px) {
            .form-row {
                flex-direction: column;
                gap: 20px;
            }
        }
    </style>
    <link rel="stylesheet" type="text/css" href="Styles/home.css">
</head>
<body>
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
    <div class="container">
        <div class="page-header">
            <div class="music-icon">
                <i class="fas fa-headphones"></i>
            </div>
            <h2>Share Your Music Experience</h2>
            <p class="subtitle">We value your opinion to make our music store better</p>
        </div>

        <form id="feedbackForm" action="InsertServlet" method="post">
            <!-- Side-by-side fields -->
            <div class="form-row">
                <div class="form-group">
                    <label for="userId">User ID</label>
                    <input type="number" id="userId" name="userId" value="<%= userId != null ? userId : "" %>" readonly>
                </div>

                <div class="form-group">
                    <label for="songId">Song/Album ID</label>
                    <input type="number" id="songId" name="songId" placeholder="Enter song or album ID" required>
                </div>
            </div>

            <div class="form-group">
                <label for="type">Feedback Type</label>
                <select id="type" name="type" required>
                    <option value="">-- Select Feedback Type --</option>
                    <option value="song_quality">Song Quality</option>
                    <option value="album_quality">Album Quality</option>
                    <option value="lyrics_quality">Lyrics Quality</option>
                    <option value="artist_performance">Artist Performance</option>
                    <option value="user_experience">User Experience</option>
                    <option value="technical_issue">Technical Issue</option>
                    <option value="suggestion">Suggestion</option>
                    <option value="other">Other</option>
                </select>
            </div>

            <div class="form-group">
                <label for="rating">Rating</label>
                <input type="number" id="rating" name="rating" min="1" max="5" placeholder="Give your rating" required>
                <div class="rating-container">
                
                </div>
            </div>

            <div class="form-group">
                <label for="comment">Comment</label>
                <textarea id="comment" name="comment"  placeholder="Tell us about your experience with us..." required></textarea>
            </div>

            <div class="btn-container">
                <button type="reset" class="btn btn-reset">Cancel</button>
                <button type="submit" class="btn btn-submit"><i class="fas fa-paper-plane"></i> Submit Feedback</button>
            </div>
        </form>
    </div>
</body>
</html>