// Form validation
document.getElementById('feedbackForm').addEventListener('submit', function(e) {
    console.log('Form submitted');
});

// Star rating interaction
const starInputs = document.querySelectorAll('.rating-stars input[type="radio"]');
const numericRating = document.getElementById('rating');

starInputs.forEach(star => {
    star.addEventListener('change', function() {
        numericRating.value = this.value;
    });
});

numericRating.addEventListener('input', function() {
    const value = parseInt(this.value);
    if (value >= 1 && value <= 5) {
        document.getElementById(`star${value}`).checked = true;
    }
});

// Initialize form fields from URL parameters (if any)
document.addEventListener('DOMContentLoaded', function() {
    const urlParams = new URLSearchParams(window.location.search);

    if (urlParams.has('userId')) {
        document.getElementById('userId').value = urlParams.get('userId');
    }

    if (urlParams.has('songId')) {
        document.getElementById('songId').value = urlParams.get('songId');
    }
});
