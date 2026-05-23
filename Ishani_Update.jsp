<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Update Song</title>
    <style>
        body {
            font-family: 'Segoe UI', sans-serif;
            background-color: #f5f5f5;
            padding: 30px;
        }

        .form-container {
            background-color: white;
            max-width: 500px;
            margin: auto;
            padding: 30px;
            box-shadow: 0 2px 10px rgba(0,0,0,0.1);
            border-radius: 10px;
        }

        h2 {
            text-align: center;
            color: #333;
        }

        label {
            display: block;
            margin-bottom: 8px;
            font-weight: 500;
        }

        input[type="text"],
        input[type="number"],
        input[type="file"] {
            width: 100%;
            padding: 10px;
            margin-bottom: 20px;
            border: 1px solid #ccc;
            border-radius: 5px;
        }

        input[type="submit"] {
            background-color: #28a745;
            color: white;
            padding: 12px 20px;
            border: none;
            width: 100%;
            font-size: 16px;
            border-radius: 5px;
            cursor: pointer;
            transition: background-color 0.3s;
        }

        input[type="submit"]:hover {
            background-color: #218838;
        }
    </style>
</head>
<body>

<%
    String id = request.getParameter("id");
String title = request.getParameter("title"); 
    String artist = request.getParameter("artist");
    String price = request.getParameter("price");
    String file_Path = request.getParameter("file_Path");

    if (id == null || id.isEmpty()) {
        out.println("<script>alert('ID is required!');window.location.href='errorPage.jsp';</script>");
    }
%>

<div class="form-container">
    <h2>Update Song Details</h2>
    <form action="Ishani_Update_Servlet" method="POST" enctype="multipart/form-data">
        <input type="hidden" name="id" value="<%= id %>">

        <label>Song Title:</label>
        <input type="text" name="title" value="<%= title %>" required>


        <label>Artist:</label>
        <input type="text" name="artist" value="<%= artist %>" required>

        <label>Price (USD):</label>
        <input type="number" name="price" step="0.01" min="0" value="<%= price %>" required>

        <label>Upload New MP3 (Optional):</label>
        <input type="file" name="file_Path" accept=".mp3">

        <input type="submit" value="Update">
    </form>
</div>

</body>
</html>
