<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Update Feedback</title>
    <link rel="stylesheet" type="text/css" href="Styles/OmiForms.css">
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
            <h2>Update Your Feedback</h2>
        </div>

        <%
            String idfeedback = request.getParameter("idfeedback");
            String userId = request.getParameter("userId");
            String songId = request.getParameter("songId");
            String type = request.getParameter("type");
            String rating = request.getParameter("rating");
            String comment = request.getParameter("comment");
            String createAt = request.getParameter("createAt");
        %>

        <form action="OmiUpdateServlet" method="post" id="feedbackForm">
            <div class="form-group">
                <label for="idfeedback">Feedback ID</label>
                <input type="number" id="idfeedback" name="idfeedback" readonly value="<%= idfeedback %>">
            </div>

            <div class="form-group">
                <label for="userId">User ID</label>
                <input type="number" id="userId" name="userId" required value="<%= userId %>">
            </div>

            <div class="form-group">
                <label for="songId">Song ID</label>
                <input type="number" id="songId" name="songId" required value="<%= songId %>">
            </div>

            <div class="form-group">
                <label for="type">Feedback Type</label>
                <select id="type" name="type" required>
                    <option value="">-- Select Feedback Type --</option>
                    <option value="song_quality" <%= "song_quality".equals(type) ? "selected" : "" %>>Song Quality</option>
                    <option value="album_quality" <%= "album_quality".equals(type) ? "selected" : "" %>>Album Quality</option>
                    <option value="lyrics_quality" <%= "lyrics_quality".equals(type) ? "selected" : "" %>>Lyrics Quality</option>
                    <option value="artist_performance" <%= "artist_performance".equals(type) ? "selected" : "" %>>Artist Performance</option>
                    <option value="user_experience" <%= "user_experience".equals(type) ? "selected" : "" %>>User Experience</option>
                    <option value="technical_issue" <%= "technical_issue".equals(type) ? "selected" : "" %>>Technical Issue</option>
                    <option value="suggestion" <%= "suggestion".equals(type) ? "selected" : "" %>>Suggestion</option>
                    <option value="other" <%= "other".equals(type) ? "selected" : "" %>>Other</option>
                </select>
            </div>

            <div class="form-group">
                <label for="rating">Rating (1-5)</label>
                <input type="number" id="rating" name="rating" min="1" max="5" required value="<%= rating %>">
            </div>

            <div class="form-group">
                <label for="comment">Comment</label>
                <textarea id="comment" name="comment" rows="4" required><%= comment %></textarea>
            </div>

            <div class="btn-container">
                <button type="reset" class="btn btn-reset">Cancel</button>
                <button type="submit" class="btn btn-submit">Update Feedback</button>
            </div>
        </form>
    </div>
</body>
</html>
