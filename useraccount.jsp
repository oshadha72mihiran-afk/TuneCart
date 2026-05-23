<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>User Details</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            background-color: #f5f7fa;
            margin: 0;
            padding: 40px;
        }
        .form-container {
            background-color: #ffffff;
            border-radius: 12px;
            box-shadow: 0 4px 12px rgba(0, 0, 0, 0.08);
            padding: 30px;
            max-width: 1100px;
            margin: auto;
        }
        .header {
            display: flex;
            justify-content: space-between;
            align-items: center;
            margin-bottom: 20px;
        }
        table {
            width: 100%;
            border-collapse: collapse;
            margin-top: 15px;
            border-radius: 8px;
            overflow: hidden;
            box-shadow: 0 2px 4px rgba(0, 0, 0, 0.05);
        }
        th {
            background-color: #f2f2f2;
            padding: 12px 10px;
            text-align: left;
            font-weight: 600;
            color: #333;
            border: 1px solid #e0e0e0;
        }
        td {
            padding: 12px 10px;
            border: 1px solid #e0e0e0;
            color: #444;
        }
        tr:nth-child(even) {
            background-color: #f9f9f9;
        }
        tr:hover {
            background-color: #f0f7ff;
        }
        .btn {
            padding: 8px 16px;
            border: none;
            border-radius: 6px;
            cursor: pointer;
            font-size: 14px;
            font-weight: 500;
            transition: all 0.2s ease;
        }
        .btn-primary {
            background-color: #4CAF50;
            color: white;
        }
        .btn-primary:hover {
            background-color: #45a049;
        }
        .btn-update {
            background-color: #3498db;
            color: white;
            margin-right: 5px;
        }
        .btn-update:hover {
            background-color: #2980b9;
        }
        .btn-delete {
            background-color: #e74c3c;
            color: white;
        }
        .btn-delete:hover {
            background-color: #c0392b;
        }
        .modal {
            display: none;
            position: fixed;
            top: 0; left: 0;
            width: 100%; height: 100%;
            background: rgba(0, 0, 0, 0.5);
            justify-content: center;
            align-items: center;
            z-index: 1000;
        }
        .modal-content {
            background: white;
            padding: 30px;
            border-radius: 10px;
            width: 450px;
            box-shadow: 0 5px 15px rgba(0, 0, 0, 0.2);
        }
        .modal-content h3 {
            margin-top: 0;
            color: #333;
        }
        .form-group {
            margin-bottom: 15px;
        }
        .form-group label {
            display: block;
            margin-bottom: 5px;
            font-weight: 500;
            color: #444;
        }
        .form-control {
            width: 100%;
            padding: 10px;
            border: 1px solid #ddd;
            border-radius: 5px;
            font-size: 14px;
            box-sizing: border-box;
        }
        .form-actions {
            display: flex;
            justify-content: flex-end;
            gap: 10px;
            margin-top: 20px;
        }
        .btn-secondary {
            background-color: #95a5a6;
            color: white;
        }
        .btn-secondary:hover {
            background-color: #7f8c8d;
        }
    </style>
</head>
<body>
<div class="form-container">
    <div class="header">
        <h2>All Users (Admin View)</h2>
        <button class="btn btn-primary" onclick="openInsertModal()">+ Insert User</button>
        <form action="LogoutServlet" method="get" style="display:inline;">     
            <input type="submit" value="Logout" class="btn btn-delete" style="margin-left: 10px;" />
        </form>
    </div>
    
    <table>
        <tr>
            <th>ID</th>
            <th>Name</th>
            <th>Email</th>
            <th>Age</th>
            <th>Address</th>
            <th>DOB</th>
            <th>NIC</th>
            <th>User Type</th>
            <th>Actions</th>
        </tr>

        <c:forEach var="user" items="${userList}">
            <tr>
                <td>${user.id}</td>
                <td>${user.name}</td>
                <td>${user.email}</td>
                <td>${user.age}</td>
                <td>${user.address}</td>
                <td>${user.dob}</td>
                <td>${user.nic}</td>
                <td>${user.userType}</td>
                <td>
                    <button class="btn btn-update" onclick='openUpdateModal(${user.id},"${user.name}","${user.email}",${user.age},"${user.address}","${user.dob}","${user.nic}","${user.userType}")'>Update</button>

                    <form action="deleteUserPopup" method="post" onsubmit="return confirm('Are you sure you want to delete this user?')" style="display:inline;">
                        <input type="hidden" name="id" value="${user.id}">
                        <input type="submit" value="Delete" class="btn btn-delete">
                    </form>
                </td>
            </tr>
        </c:forEach>
    </table>
</div>

<!-- Update User Modal -->
<div class="modal" id="updateModal">
    <div class="modal-content">
        <h3>Update User</h3>
        <form action="updateUserPopup" method="post">
            <input type="hidden" name="id" id="uid">
            
            <div class="form-group">
                <label for="uname">Name:</label>
                <input type="text" class="form-control" name="name" id="uname" required>
            </div>
            
            <div class="form-group">
                <label for="uemail">Email:</label>
                <input type="text" class="form-control" name="email" id="uemail" readonly>
            </div>
            
            <div class="form-group">
                <label for="uage">Age:</label>
                <input type="number" class="form-control" name="age" id="uage" required>
            </div>
            
            <div class="form-group">
                <label for="uaddress">Address:</label>
                <input type="text" class="form-control" name="address" id="uaddress" required>
            </div>
            
            <div class="form-group">
                <label for="udob">DOB:</label>
                <input type="date" class="form-control" name="dob" id="udob" required>
            </div>
            
            <div class="form-group">
                <label for="unic">NIC:</label>
                <input type="text" class="form-control" name="nic" id="unic" required>
            </div>
            
            <div class="form-group">
                <label for="utype">User Type:</label>
                <select class="form-control" name="userType" id="utype">
                    <option value="user">User</option>
                    <option value="admin">Admin</option>
                    <option value="artist">Artist</option>
                </select>
            </div>
            
            <div class="form-actions">
                <button type="button" class="btn btn-secondary" onclick="closeModal('updateModal')">Cancel</button>
                <input type="submit" class="btn btn-primary" value="Update">
            </div>
        </form>
    </div>
</div>

<!-- Insert User Modal -->
<div class="modal" id="insertModal">
    <div class="modal-content">
        <h3>Insert New User</h3>
        <form id="insertForm" action="insertUserPopup" method="post" onsubmit="return validateInsertForm();">

            <div class="form-group">
                <label for="iname">Name:</label>
                <input type="text" class="form-control" name="name" id="iname" required>
            </div>
            
            <div class="form-group">
                <label for="iemail">Email:</label>
                <input type="email" class="form-control" name="email" id="iemail" required>

            </div>
            
            <div class="form-group">
                <label for="iage">Age:</label>
                <input type="number" class="form-control" name="age" id="iage" required>
            </div>
            
            <div class="form-group">
                <label for="iaddress">Address:</label>
                <input type="text" class="form-control" name="address" id="iaddress" required>
            </div>
            
            <div class="form-group">
                <label for="idob">DOB:</label>
                <input type="date" class="form-control" name="dob" id="idob" required>
            </div>
            
            <div class="form-group">
                <label for="inic">NIC:</label>
                <input type="text" class="form-control" name="nic" id="inic" required>
            </div>
            
            <div class="form-group">
                <label for="itype">User Type:</label>
                <select class="form-control" name="userType" id="itype">
                    <option value="user">User</option>
                    <option value="admin">Admin</option>
                    <option value="artist">Artist</option>
                </select>
            </div>
            <div class="form-group">
			    <label for="iusername">Username:</label>
			    <input type="text" class="form-control" name="username" id="iusername" required>
			</div>
			
			<div class="form-group">
			    <label for="ipassword">Password:</label>
			    <input type="password" class="form-control" name="password" id="ipassword" required>
			</div>
            
            
            <div class="form-actions">
                <button type="button" class="btn btn-secondary" onclick="closeModal('insertModal')">Cancel</button>
                <input type="submit" class="btn btn-primary" value="Insert">
            </div>
        </form>
    </div>
</div>

<script>
function openUpdateModal(id, name, email, age, address, dob, nic, userType) {
    document.getElementById('uid').value = id;
    document.getElementById('uname').value = name;
    document.getElementById('uemail').value = email;
    document.getElementById('uage').value = age;
    document.getElementById('uaddress').value = address;
    document.getElementById('udob').value = dob;
    document.getElementById('unic').value = nic;
    document.getElementById('utype').value = userType;
    document.getElementById('updateModal').style.display = 'flex';
}


    // Clear any previous values
	function openInsertModal() {
	    document.getElementById('iname').value = '';
	    document.getElementById('iemail').value = '';
	    document.getElementById('iage').value = '';
	    document.getElementById('iaddress').value = '';
	    document.getElementById('idob').value = '';
	    document.getElementById('inic').value = '';
	    document.getElementById('itype').value = 'user';
	    document.getElementById('iusername').value = '';
	    document.getElementById('ipassword').value = '';
	    document.getElementById('insertModal').style.display = 'flex';
	}



function closeModal(modalId) {
    document.getElementById(modalId).style.display = 'none';
}

function validateInsertForm() {
    const name = document.getElementById('iname').value.trim();
    const email = document.getElementById('iemail').value.trim(); // still required, but not pattern-validated
    const age = document.getElementById('iage').value;
    const address = document.getElementById('iaddress').value.trim();
    const dob = document.getElementById('idob').value;
    const nic = document.getElementById('inic').value.trim();
    const username = document.getElementById('iusername').value.trim();
    const password = document.getElementById('ipassword').value;

    const nicPattern = /^[0-9]{9}[VvXx]$|^[0-9]{12}$/;
    const addressPattern = /^[A-Za-z0-9\s,./-]{5,100}$/;

    if (!name || !email || !age || !address || !dob || !nic || !username || !password) {
        alert("Please fill out all fields.");
        return false;
    }

    if (!addressPattern.test(address)) {
        alert("Address must be 5-100 characters with only letters, numbers, spaces, and ,./-");
        return false;
    }

    if (isNaN(age) || age < 1 || age > 150) {
        alert("Please enter a valid age.");
        return false;
    }

    const selectedDOB = new Date(dob);
    const today = new Date();
    if (selectedDOB > today) {
        alert("Date of Birth cannot be a future date.");
        return false;
    }

    if (!nicPattern.test(nic)) {
        alert("Please enter a valid NIC (e.g., 123456789V or 200012345678).");
        return false;
    }

    if (password.length < 6) {
        alert("Password must be at least 6 characters long.");
        return false;
    }

    return true;
}

</script>
</body>
</html>