// Function to confirm deletion of an event
function confirmDelete() {
    // This will display a native browser confirmation dialog.
    // In a real application, you'd use a custom modal for better UX.
    return confirm("Are you sure you want to delete this event?");
}

// You can add more client-side JavaScript here if needed,
// for example, form validation, dynamic content loading, etc.

// Example: Simple animation for messages (optional)
document.addEventListener('DOMContentLoaded', () => {
    const messages = document.querySelectorAll('.message');
    messages.forEach(message => {
        message.style.opacity = '0';
        message.style.transform = 'translateY(-10px)';
        setTimeout(() => {
            message.style.transition = 'opacity 0.5s ease-out, transform 0.5s ease-out';
            message.style.opacity = '1';
            message.style.transform = 'translateY(0)';
        }, 100); // Small delay to ensure CSS transition applies
    });
});
