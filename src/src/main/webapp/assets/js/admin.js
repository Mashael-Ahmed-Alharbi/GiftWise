document.querySelectorAll('.delete-form').forEach(form => {
    form.addEventListener('submit', event => {
        if (!window.confirm('Delete this gift? It will also be removed from saved lists.')) event.preventDefault();
    });
});
