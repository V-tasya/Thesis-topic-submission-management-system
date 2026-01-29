document.addEventListener('DOMContentLoaded', function() {
    const rejectSection = document.getElementById('rejectSection');
    const rejectForm = document.getElementById('rejectForm');
    const commentField = document.getElementById('komentarz');
    const errorMsg = document.getElementById('error-msg');

    window.showRejectForm = function() {
        rejectSection.style.display = 'block';
        commentField.focus();
    };

    if (rejectForm) {
        rejectForm.onsubmit = function(e) {
            const comment = commentField.value.trim();

            if (comment.length === 0) {
                errorMsg.style.display = 'block';
                commentField.style.borderColor = 'red';
                e.preventDefault();
                return false;
            }
        };
    }
});