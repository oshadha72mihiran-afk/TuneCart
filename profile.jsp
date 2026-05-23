<%@ page contentType="text/html; charset=UTF-8" language="java" %>
<%@ page import="java.util.*, songs.Song, user.User" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>🎵 My Profile - TuneKart</title>
    <link href="https://fonts.googleapis.com/css2?family=Poppins:wght@400;500;600;700&display=swap" rel="stylesheet">
    <link href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.0.0-beta3/css/all.min.css" rel="stylesheet">
 
   <link rel="stylesheet" type="text/css" href="Styles/profile.css">
</head>
<body>

<!-- Navbar -->
<div class="navbar">
    <div class="logo">
        <i class="fas fa-music"></i>
        TuneKart
    </div>
    <div class="nav-links">
        <a href="home.jsp"><i class="fas fa-home"></i> Home</a>
        <a href="songs"><i class="fas fa-headphones"></i> View All Songs</a>
        <a href="Insert.jsp"><i class="fa-solid fa-comments"></i> Give Feedback</a>
        <a href="logout"><i class="fas fa-sign-out-alt"></i> Logout</a>
    </div>
</div>

<div class="content">
    <div class="page-title">
        <h2>My TuneKart Profile</h2>
    </div>

    <!-- User Profile Section -->
    <%
        User user = (User) request.getAttribute("user");
        if (user != null) {
    %>
    <div class="user-profile">
        <div class="profile-header">
            <h3><i class="fas fa-user-circle"></i> Profile Details</h3>
            <button class="edit-btn" onclick="openModal()"><i class="fas fa-edit"></i> Edit Profile</button>
        </div>
        <div class="profile-details">
            <div class="detail-item">
                <div class="detail-label">Email</div>
                <div class="detail-value"><%= user.getEmail() %></div>
            </div>
            <div class="detail-item">
                <div class="detail-label">Name</div>
                <div class="detail-value"><%= user.getName() %></div>
            </div>
            <div class="detail-item">
                <div class="detail-label">Age</div>
                <div class="detail-value"><%= user.getAge() %></div>
            </div>
            <div class="detail-item">
                <div class="detail-label">NIC</div>
                <div class="detail-value"><%= user.getNic() %></div>
            </div>
            <div class="detail-item">
                <div class="detail-label">Date of Birth</div>
                <div class="detail-value"><%= user.getDob() %></div>
            </div>
            <div class="detail-item">
                <div class="detail-label">Address</div>
                <div class="detail-value"><%= user.getAddress() %></div>
            </div>
        </div>
    </div>

    <!-- Edit Modal -->
    <div class="modal" id="editModal">
        <div class="modal-content">
            <div class="modal-header">
                <h3><i class="fas fa-edit"></i> Edit Profile</h3>
                <button class="modal-close" onclick="closeModal()">&times;</button>
            </div>
            <form action="updateProfile" method="post">
                <input type="hidden" name="email" value="<%= user.getEmail() %>">
                
                <div class="form-group">
                    <label class="form-label" for="name">Name</label>
                    <input type="text" id="name" name="name" class="form-control" value="<%= user.getName() %>" required>
                </div>
                
                <div class="form-group">
                    <label class="form-label" for="age">Age</label>
                    <input type="number" id="age" name="age" class="form-control" value="<%= user.getAge() %>" required>
                </div>
                
                <div class="form-group">
                    <label class="form-label" for="nic">NIC</label>
                    <input type="text" id="nic" name="nic" class="form-control" value="<%= user.getNic() %>" required>
                </div>
                
                <div class="form-group">
                    <label class="form-label" for="dob">Date of Birth</label>
                    <input type="date" id="dob" name="dob" class="form-control" value="<%= user.getDob() %>" required>
                </div>
                
                <div class="form-group">
                    <label class="form-label" for="address">Address</label>
                    <input type="text" id="address" name="address" class="form-control" value="<%= user.getAddress() %>" required>
                </div>
                
                <div class="btn-group">
                    <button type="button" class="btn btn-cancel" onclick="closeModal()">Cancel</button>
                    <button type="submit" class="btn btn-save">Save Changes</button>
                </div>
            </form>
        </div>
    </div>
    <%
        }
    %>

    <div class="section-header">
        <i class="fas fa-music"></i>
        <h2 class="section-title">Your Purchased Songs</h2>
    </div>

    <%
        List<Song> songs = (List<Song>) request.getAttribute("songs");
        List<Integer> purchasedSongIds = (List<Integer>) request.getAttribute("purchasedSongs");

        if (songs != null && purchasedSongIds != null && !purchasedSongIds.isEmpty()) {
    %>
    <div class="song-container">
    <%
        for (Song song : songs) {
            if (purchasedSongIds.contains(song.getId())) {
    %>
        <div class="song-card">
            <div class="song-header">
                <h3 class="song-title"><%= song.getTitle() %></h3>
                <div class="song-artist"><i class="fas fa-user"></i> <%= song.getArtist() %></div>
            </div>
            <div class="song-body">
                <audio controls>
                    <source src="<%= song.getFilePath().replace(" ", "%20") %>" type="audio/mpeg">
                    Your browser does not support the audio tag.
                </audio>
                <form action="deletePurchase" method="post" onsubmit="return confirm('Are you sure you want to delete this song from your purchases?');">
                    <input type="hidden" name="songId" value="<%= song.getId() %>">
                    <button type="submit" class="delete-btn">
                        <i class="fas fa-trash-alt"></i> Remove from Library
                    </button>
                </form>
            </div>
        </div>
    <%
            }
        }
    %>
    </div>
    <%
        } else {
    %>
        <div class="no-songs">
            <i class="fas fa-music"></i>
            <p>You haven't purchased any songs yet.</p>
        </div>
    <%
        }
    %>
</div>

<script>
    function openModal() {
        document.getElementById('editModal').style.display = 'block';
    }
    
    function closeModal() {
        document.getElementById('editModal').style.display = 'none';
    }
    
    // Close modal when clicking outside
    window.onclick = function(event) {
        const modal = document.getElementById('editModal');
        if (event.target == modal) {
            closeModal();
        }
    }
</script>

</body>
</html>