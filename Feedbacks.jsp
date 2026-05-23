<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
    
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>All Feedbacks</title>
    <link rel="stylesheet" type="text/css" href="Styles/OmiTables.css">
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.0.0/css/all.min.css">
    <script type="text/javascript" src="Styles/OmiTables.js"></script>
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
        <h2>All User Feedbacks</h2>
        
        <div class="table-container">
            <table>
                <thead>
                    <tr>
                        <th>ID</th>
                        <th>User ID</th>
                        <th>Song ID</th>
                        <th>Type</th>
                        <th>Rating</th>
                        <th>Comment</th>
                        <th>Created At</th>
                        <th>Action</th>
                    </tr>
                </thead>
                <tbody>
                    <c:forEach var="fbList" items="${allFeedback}">
                        <tr>
                            <td>${fbList.idfeedback}</td>
                            <td>${fbList.userId}</td>
                            <td>${fbList.songId}</td>
                            <td>${fbList.type}</td>
                            <td>
                                <div class="rating-display">
                                    <c:forEach begin="1" end="5" var="i">
                                        <c:choose>
                                            <c:when test="${i <= fbList.rating}">
                                                <i class="fas fa-star"></i>
                                            </c:when>
                                            <c:otherwise>
                                                <i class="far fa-star"></i>
                                            </c:otherwise>
                                        </c:choose>
                                    </c:forEach>
                                </div>
                            </td>
                            <td class="comment-cell" title="${fbList.comment}">${fbList.comment}</td>
                            <td>${fbList.createAt}</td>
                            
                            <td class="action-cell">
                                <a href="OmiUpdate.jsp?idfeedback=${fbList.idfeedback}&userId=${fbList.userId}&songId=${fbList.songId}&type=${fbList.type}&rating=${fbList.rating}&comment=${fbList.comment}&createAt=${fbList.createAt}" class="btn btn-edit">
                                    <i class="fas fa-edit"></i> Edit
                                </a>
                                
                                <form action="OmiDeleteServlet" method="post" style="display: inline;">
                                    <input type="hidden" name="idfeedback" value="${fbList.idfeedback}" />
                                    <button type="submit" class="btn btn-delete">
                                        <i class="fas fa-trash-alt"></i> Delete
                                    </button>
                                </form>
                            </td>
                        </tr>
                    </c:forEach>
                </tbody>
            </table>
        </div>
    </div>

    
</body>
</html>