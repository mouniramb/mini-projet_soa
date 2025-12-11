const apiUrl = "http://localhost:8081/api/bugs";

// Charger tous les bugs au démarrage
window.onload = loadBugs;

function loadBugs() {
    fetch(apiUrl)
        .then(res => res.json())
        .then(data => {
            const tbody = document.querySelector("#bug-table tbody");
            tbody.innerHTML = "";
            data.forEach(bug => addBugToTable(bug));
        })
        .catch(err => console.error("Erreur de chargement :", err));
}

// Ajouter un bug dans le tableau avec les boutons Modifier et Supprimer
function addBugToTable(bug) {
    const tbody = document.querySelector("#bug-table tbody");
    const tr = document.createElement("tr");

    // Le contenu du tableau
    tr.innerHTML = `
        <td>${bug.id}</td>
        <td>${bug.title}</td>
        <td>${bug.status}</td>
        <td>${bug.assignedTo}</td>
        <td>
            <button class="edit-btn" onclick="editBug(${bug.id})">Modifier</button>
            <button class="delete-btn" onclick="deleteBug(${bug.id})">Supprimer</button>
        </td>
    `;

    tbody.appendChild(tr);
}

// Récupérer les données du formulaire
function getBugFromForm() {
    return {
        id: document.getElementById("id").value || null,
        title: document.getElementById("title").value,
        description: document.getElementById("description").value,
        priority: document.getElementById("priority").value,
        status: document.getElementById("status").value,
        assignedTo: document.getElementById("assignedTo").value,
        createdAt: document.getElementById("createdAt").value
    };
}

// Vider le formulaire
function clearForm() {
    document.getElementById("id").value = "";
    document.getElementById("title").value = "";
    document.getElementById("description").value = "";
    document.getElementById("priority").value = "Low";
    document.getElementById("status").value = "Open";
    document.getElementById("assignedTo").value = "";
    document.getElementById("createdAt").value = "";
}

// Bouton Enregistrer
document.getElementById("bug-form").addEventListener("submit", function(e) {
    e.preventDefault();
    const bug = getBugFromForm();

    if (!bug.id) {
        // Ajouter un nouveau bug
        fetch(apiUrl, {
            method: "POST",
            headers: { "Content-Type": "application/json" },
            body: JSON.stringify(bug)
        })
        .then(res => res.json())
        .then(newBug => {
            addBugToTable(newBug); // Ajouter dans le tableau avec les boutons
            clearForm();
        })
        .catch(err => console.error("Erreur ajout :", err));
    } else {
        // Modifier un bug existant
        fetch(`${apiUrl}/${bug.id}`, {
            method: "PUT",
            headers: { "Content-Type": "application/json" },
            body: JSON.stringify(bug)
        })
        .then(res => res.json())
        .then(updatedBug => {
            loadBugs(); // Recharge le tableau pour mettre à jour les boutons
            clearForm();
        })
        .catch(err => console.error("Erreur modification :", err));
    }
});

// Préparer le formulaire pour modification
function editBug(id) {
    fetch(`${apiUrl}/${id}`)
        .then(res => res.json())
        .then(bug => {
            document.getElementById("id").value = bug.id;
            document.getElementById("title").value = bug.title;
            document.getElementById("description").value = bug.description;
            document.getElementById("priority").value = bug.priority;
            document.getElementById("status").value = bug.status;
            document.getElementById("assignedTo").value = bug.assignedTo;
            document.getElementById("createdAt").value = bug.createdAt.split("T")[0];
        })
        .catch(err => console.error("Erreur récupération :", err));
}

// Supprimer un bug
function deleteBug(id) {
    fetch(`${apiUrl}/${id}`, { method: "DELETE" })
        .then(() => loadBugs())
        .catch(err => console.error("Erreur suppression :", err));
}




