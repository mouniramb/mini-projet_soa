// Charger et afficher les bugs
async function loadBugs() {
    const response = await fetch("/api/bugs");
    const bugs = await response.json();
    const tbody = document.querySelector("#bug-table tbody");
    tbody.innerHTML = "";

    bugs.forEach(bug => {
        const tr = document.createElement("tr");
        tr.innerHTML = `
            <td>${bug.id}</td>
            <td>${bug.title}</td>
            <td>${bug.status}</td>
            <td>${bug.assignedTo}</td>
            <td>
                <button onclick="editBug(${bug.id})">Modifier</button>
                <button onclick="deleteBug(${bug.id})">Supprimer</button>
            </td>
        `;
        tbody.appendChild(tr);
    });
}

// Ajouter ou modifier un bug
document.getElementById("bug-form").addEventListener("submit", async (e) => {
    e.preventDefault();

    const bug = {
        id: parseInt(document.getElementById("id").value),
        title: document.getElementById("title").value,
        description: document.getElementById("description").value,
        priority: document.getElementById("priority").value,
        status: document.getElementById("status").value,
        assignedTo: document.getElementById("assignedTo").value,
        createdAt: document.getElementById("createdAt").value
    };

    // Essayer PUT pour modifier, sinon POST pour ajouter
    await fetch(`/api/bugs/${bug.id}`, {
        method: "PUT",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify(bug)
    }).then(async res => {
        if (res.status === 404) {
            await fetch("/api/bugs", {
                method: "POST",
                headers: { "Content-Type": "application/json" },
                body: JSON.stringify(bug)
            });
        }
    });

    document.getElementById("bug-form").reset();
    loadBugs();
});

// Pré-remplir le formulaire pour modification
async function editBug(id) {
    const response = await fetch("/api/bugs");
    const bugs = await response.json();
    const bug = bugs.find(b => b.id === id);
    if (!bug) return;

    document.getElementById("id").value = bug.id;
    document.getElementById("title").value = bug.title;
    document.getElementById("description").value = bug.description;
    document.getElementById("priority").value = bug.priority;
    document.getElementById("status").value = bug.status;
    document.getElementById("assignedTo").value = bug.assignedTo;
    document.getElementById("createdAt").value = bug.createdAt;
}

// Supprimer un bug
async function deleteBug(id) {
    await fetch(`/api/bugs/${id}`, { method: "DELETE" });
    loadBugs();
}

// Charger les bugs au démarrage
loadBugs();


