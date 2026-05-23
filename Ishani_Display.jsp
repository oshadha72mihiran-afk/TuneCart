<%@ page language="java" contentType="text/html; charset=UTF-8" 
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
<link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.0.0/css/all.min.css">

<style>
    body {
        font-family: Arial, sans-serif;
        background-color: #f1f1f1;
        margin: 0;
        padding: 0;
    }
    
    table {
        width: 100%;
        border-collapse: collapse;
        margin-top: 20px;
    }

    th, td {
        padding: 12px;
        text-align: left;
        border-bottom: 1px solid #ddd;
    }

    th {
        background-color: #4CAF50;
        color: white;
    }

    tr:nth-child(even) {
        background-color: #f2f2f2;
    }

    tr:hover {
        background-color: #ddd;
    }

    button {
        background-color: #4CAF50;
        color: white;
        border: none;
        padding: 10px 20px;
        cursor: pointer;
        border-radius: 4px;
        font-size: 14px;
    }
    .delete-button{
     background-color: red;
        color: white;
        border: none;
        padding: 10px 20px;
        cursor: pointer;
        border-radius: 4px;
        font-size: 14px;
    }
    .delete-button:hover{
     background-color: #8B0000;
       
    }

    button:hover {
        background-color: #45a049;
    }

    a {
        text-decoration: none;
    }

    form {
        display: inline;
    }
</style>
</head>
<body>
<!-- Upload Button -->
    <div style="text-align: right; padding: 20px;">
        <a href="insertSong.jsp" style="text-decoration: none;">
            <button style="background-color: #007BFF;">
                <i class="fas fa-upload"></i> Upload Song
            </button>
        </a>
        <form action="LogoutServlet" method="get">
        <button class="delete-button">
            <i class="fas fa-sign-out-alt"></i> Logout
        </button>
    </form>
    </div>
    <table>
        <tr>
            <th>Id</th>
            <th>Song_Title</th>
            <th>Artist</th>
            <th>Price</th>
            <th>File_Path</th>
            <th>Actions</th>
        </tr>

        <c:forEach var="song" items="${allSongs}">
            <tr>
               <td>${song.id}</td>
				<td>${song.title}</td>
				<td>${song.artist}</td>
				<td>${song.price}</td>
				<td>${song.file_path}</td>

                <td>
                    <a href="Ishani_Update.jsp?id=${song.id}&title=${song.title}&artist=${song.artist}&price=${song.price}&file_path=${song.file_path}">

                        <button>Update</button>
                    </a>

                    <form action="Ishani_Delete_Servlet" method="post">
                        <input type="hidden" name="id" value="${song.id}"/>
                        <button class="delete-button">Delete</button>
                    </form>
                </td>
            </tr>
        </c:forEach>
    </table>
</body>
</html>
