
async function loadProposals() {
    const table = document.getElementById('proposalList');
    const message = document.getElementById('message');

    try {
        const response = await fetch('/api/proposals');

        if (!response.ok) throw new Error('Unable to load proposals');

        const proposals = await response.json();
        table.innerHTML = '';

        if (proposals.length === 0) {
            message.textContent = 'No proposals found.';
            return;
        }

        message.textContent = proposals.length + ' proposal(s) found.';

        proposals.forEach(p => {
            const row = document.createElement('tr');

            [p.clientName, p.projectTitle, '₹' + p.budget,
                p.deliveryDays + ' days'].forEach(value => {
                const cell = document.createElement('td');
                cell.textContent = value ?? '';
                row.appendChild(cell);
            });

            const statusCell = document.createElement('td');
            const status = document.createElement('span');
            status.className = 'status';
            status.textContent = p.status;
            statusCell.appendChild(status);
            row.appendChild(statusCell);

            const actionCell = document.createElement('td');

            const editButton = document.createElement('button');
            editButton.textContent = 'Edit';
            editButton.onclick = () => editProposal(p.id);

            const deleteButton = document.createElement('button');
            deleteButton.textContent = 'Delete';
            deleteButton.style.background = '#e74c3c';
            deleteButton.onclick = () => deleteProposal(p.id);

            actionCell.append(editButton, deleteButton);
            row.appendChild(actionCell);
            table.appendChild(row);
        });

    } catch (error) {
        message.textContent = 'Error loading proposals.';
        console.error(error);
    }
}

// Create proposal
async function createProposal(event) {
    event.preventDefault();

    const proposal = {
        clientName: document.getElementById('clientName').value.trim(),
        projectTitle: document.getElementById('projectName').value.trim(),
        description: document.getElementById('description').value.trim(),
        budget: Number(document.getElementById('budget').value),
        deliveryDays: Number(document.getElementById('deliveryDays').value),
        status: document.getElementById('status').value
    };

    try {
        const response = await fetch('/api/proposals', {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify(proposal)
        });

        if (!response.ok) throw new Error('Save failed');

        document.getElementById('createProposalForm').reset();
        document.getElementById('proposalForm').style.display = 'none';

        alert('Proposal created successfully!');
        loadProposals();

    } catch (error) {
        alert('Unable to create proposal. Please try again.');
        console.error(error);
    }
}

async function editProposal(id) {
    const response = await fetch('/api/proposals/' + id);
    if (!response.ok) return alert('Unable to fetch proposal.');

    const p = await response.json();
    const budget = prompt('Enter new budget:', p.budget);

    if (budget === null) return;

    if (budget.trim() === '' || !Number.isFinite(Number(budget)) || Number(budget) < 0) {
        alert('Please enter a valid budget.');
        return;
    }

    const updated = {
        clientName: p.clientName,
        projectTitle: p.projectTitle,
        description: p.description,
        budget: Number(budget),
        deliveryDays: p.deliveryDays,
        status: p.status
    };

    const updateResponse = await fetch('/api/proposals/' + id, {
        method: 'PUT',
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify(updated)
    });

    if (updateResponse.ok) loadProposals();
    else alert('Unable to update proposal.');
}

async function deleteProposal(id) {
    if (!confirm('Are you sure you want to delete this proposal?')) return;

    const response = await fetch('/api/proposals/' + id, {
        method: 'DELETE'
    });

    if (response.ok) loadProposals();
    else alert('Unable to delete proposal.');
}

document.getElementById('refreshBtn').addEventListener('click', loadProposals);
document.getElementById('createBtn').addEventListener('click', () => {
    document.getElementById('proposalForm').style.display = 'block';
});

document.getElementById('cancelBtn').addEventListener('click', () => {
    document.getElementById('proposalForm').style.display = 'none';
});

document.getElementById('createProposalForm').addEventListener('submit', createProposal);

loadProposals();
