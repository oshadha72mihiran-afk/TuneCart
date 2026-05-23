<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="java.util.*" %>
<%
    String songId = request.getAttribute("songId").toString();
    String title = (String) request.getAttribute("songTitle");
    String artist = (String) request.getAttribute("songArtist");
    String price = String.valueOf(request.getAttribute("songPrice"));
%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Confirm Payment</title>
    <link rel="stylesheet" type="text/css" href="Styles/payment.css">
    
</head>
<body>
<div class="container">
    <h2>🎧 Confirm Payment</h2>
    <div class="song-info">
        <div><strong>Title:</strong> <%= title %></div>
        <div><strong>Artist:</strong> <%= artist %></div>
        <div><strong>Price:</strong> $<%= price %></div>
    </div>
    <form action="ConfirmPaymentServlet" method="post" onsubmit="return validateForm()">
        <input type="hidden" name="songId" value="<%= songId %>">
        
        <div class="form-group">
            <label for="cardNumber">Card Number</label>
            <div class="card-input-container">
                <input type="text" id="cardNumber" name="cardNumber" maxlength="16" required pattern="[0-9]{16}" placeholder="1234 5678 9012 3456">
            </div>
        </div>
        
        <div class="form-group">
            <label for="cardName">Cardholder Name</label>
            <input type="text" id="cardName" name="cardName" required placeholder="Your Name">
        </div>
        
        <div class="expiry-cvv-container">
            <div class="form-group">
                <label for="expiry">Expiry Date (MM/YY)</label>
                <input type="text" id="expiry" name="expiry" required pattern="(0[1-9]|1[0-2])\/\d{2}" placeholder="MM/YY">
            </div>
            
            <div class="form-group">
                <label for="cvv">CVV</label>
                <input type="number" id="cvv" name="cvv" maxlength="3" required placeholder="123">
            </div>
        </div>
        
        <div class="form-group">
            <label for="price">Price</label>
            <input type="text" id="price" name="price" value="<%= price %>" class="readonly" readonly>
        </div>
        
        <div class="buttons">
            <input type="submit" value="Confirm Purchase" class="btn btn-primary">
            <input type="button" value="Cancel" onclick="window.location.href='songs';" class="btn btn-cancel">
        </div>
    </form>
</div>
<script>
function validateForm() {
    const cardNumber = document.getElementById("cardNumber").value.trim();
    const cardName = document.getElementById("cardName").value.trim();
    const expiry = document.getElementById("expiry").value.trim();
    const cvv = document.getElementById("cvv").value.trim();

    const cardNumberRegex = /^[0-9]{16}$/;
    const cardNameRegex = /^[A-Za-z\s]{2,}$/;
    const expiryRegex = /^(0[1-9]|1[0-2])\/\d{2}$/;
    const cvvRegex = /^[0-9]{3}$/;

    if (!cardNumberRegex.test(cardNumber)) {
        alert("Card number must be exactly 16 digits.");
        return false;
    }

    if (!cardNameRegex.test(cardName)) {
        alert("Cardholder name must contain only letters and spaces.");
        return false;
    }

    if (!expiryRegex.test(expiry)) {
        alert("Invalid expiry format. Use MM/YY.");
        return false;
    } else {
        const parts = expiry.split("/");
        const expMonth = parseInt(parts[0], 10);
        const expYear = parseInt("20" + parts[1], 10);
        const today = new Date();
        const thisMonth = today.getMonth() + 1;
        const thisYear = today.getFullYear();

        if (expYear < thisYear || (expYear === thisYear && expMonth < thisMonth)) {
            alert("Card expiry date cannot be in the past.");
            return false;
        }
    }

    if (!cvvRegex.test(cvv)) {
        alert("CVV must be exactly 3 digits.");
        return false;
    }

    return true;
}

// Format card number input to only digits (no spaces)
document.getElementById('cardNumber').addEventListener('input', function(e) {
    this.value = this.value.replace(/\D/g, '');
});
</script>

</body>
</html>