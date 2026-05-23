<%@ page import="java.util.*, songs.Song" %>
<%@ page contentType="text/html; charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>🎶 TuneKart - All Songs</title>
    <link href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.0.0-beta3/css/all.min.css" rel="stylesheet">
    <link rel="stylesheet" type="text/css" href="Styles/songs.css">
</head>
<body>

<!-- 🔷 Navigation Bar -->
<div class="navbar">
    <div class="logo">
        <i class="fas fa-music"></i>
        TuneKart
    </div>
    <div class="nav-links">
        <a href="home.jsp"><i class="fas fa-home"></i> Home</a>
        
        <a href="profile"><i class="fas fa-user"></i> My Songs</a>
        <a href="logout"><i class="fas fa-sign-out-alt"></i> Logout</a>
    </div>
</div>

<div class="container">
    <div class="page-header">
        <h2><i class="fas fa-headphones"></i> All Songs</h2>
        <p>Discover and purchase the latest tracks from our collection</p>
    </div>

    <div class="songs-grid">
    <%
        List<Song> songs = (List<Song>) request.getAttribute("songs");
        List<Integer> purchasedSongIds = (List<Integer>) session.getAttribute("purchasedSongs");
        
        String userEmail = (String) session.getAttribute("userEmail");

        if (songs != null && !songs.isEmpty()) {
            for (Song song : songs) {
                boolean isPurchased = purchasedSongIds != null && purchasedSongIds.contains(song.getId());
    %>
        <div class="song-card">
            <div class="song-card-header">
                <h3 class="song-title"><%= song.getTitle() %></h3>
                <div class="song-artist"><i class="fas fa-user-circle"></i> <%= song.getArtist() %></div>
            </div>
            <div class="song-card-body">
                <div class="song-price"><i class="fas fa-tag"></i> $<%= String.format("%.2f", song.getPrice()) %></div>

                <div class="song-controls">
                <% if (userEmail == null) { %>
                    <button class="btn btn-disabled"><i class="fas fa-lock"></i> Login to listen</button>
                <% } else if (isPurchased) { %>
                    <audio controls>
                        <source src="<%= song.getFilePath().replace(" ", "%20") %>" type="audio/mpeg">
                        Your browser does not support the audio tag.
                    </audio>
                <% } else { %>
                    <form action="paySong" method="post">
                        <input type="hidden" name="songId" value="<%= song.getId() %>">
                        <button class="btn btn-primary" type="submit"><i class="fas fa-shopping-cart"></i> Buy This Song</button>
                    </form>
                <% } %>
                </div>
            </div>
        </div>
    <%
            }
        } else {
    %>
        <div class="empty-state">
            <i class="fas fa-music"></i>
            <p>No songs found.</p>
        </div>
    <%
        }
    %>
    </div>
</div>

</body>
</html>