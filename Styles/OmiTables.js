
document.addEventListener('DOMContentLoaded', function() {
    // Add click event to comment cells to show full text
    const commentCells = document.querySelectorAll('.comment-cell');
    
    commentCells.forEach(cell => {
        cell.addEventListener('click', function() {
            const fullText = this.getAttribute('title');
            if (fullText && fullText !== this.textContent) {
                this.classList.toggle('expanded');
                
                if (this.classList.contains('expanded')) {
                    this.style.whiteSpace = 'normal';
                    this.style.overflow = 'visible';
                    this.style.textOverflow = 'clip';
                } else {
                    this.style.whiteSpace = 'nowrap';
                    this.style.overflow = 'hidden';
                    this.style.textOverflow = 'ellipsis';
                }
            }
        });
        
        // Add cursor pointer if there's more text to show
        if (cell.getAttribute('title') && cell.getAttribute('title') !== cell.textContent) {
            cell.style.cursor = 'pointer';
        }
    });
    
    // Confirm before delete
    const deleteForms = document.querySelectorAll('form[action="OmiDeleteServlet"]');
    
    deleteForms.forEach(form => {
        form.addEventListener('submit', function(e) {
            if (!confirm('Are you sure you want to delete this feedback?')) {
                e.preventDefault();
            }
        });
    });
    
    // Add animation to table rows
    const tableRows = document.querySelectorAll('tbody tr');
    
    tableRows.forEach((row, index) => {
        // Add slight delay for each row
        row.style.transitionDelay = `${index * 0.05}s`;
        row.style.opacity = '0';
        row.style.transform = 'translateX(-20px)';
        
        setTimeout(() => {
            row.style.opacity = '1';
            row.style.transform = 'translateX(0)';
        }, 100 + (index * 50));
    });
    
    // Add hover effect to buttons
    const buttons = document.querySelectorAll('.btn');
    buttons.forEach(button => {
        button.addEventListener('mouseenter', function() {
            this.style.transform = 'translateY(-2px)';
        });
        button.addEventListener('mouseleave', function() {
            this.style.transform = 'translateY(0)';
        });
    });
});