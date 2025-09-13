function checkIn() {
    fetch(`/api/attendance/checkin?empId=${empId.value}&name=${name.value}`, {
        method: 'POST'
    }).then(loadAttendance);
}

function loadAttendance() {
    fetch('/api/attendance')
        .then(r => r.json())
        .then(d => {
            rows.innerHTML = d.map(a =>
                `<tr>
                    <td>${a.id}</td>
                    <td>${a.employeeName}</td>
                    <td>${a.status}</td>
                    <td><button onclick="checkOut(${a.id})">Check Out</button></td>
                </tr>`
            ).join('');
        });
}

function checkOut(id) {
    fetch(`/api/attendance/checkout/${id}`, { method: 'POST' })
        .then(loadAttendance);
}

function loadPending() {
    fetch('/api/admin/pending')
        .then(r => r.json())
        .then(d => {
            adminRows.innerHTML = d.map(a =>
                `<tr>
                    <td>${a.id}</td>
                    <td>${a.employeeName}</td>
                    <td><button onclick="approve(${a.id})">Approve</button></td>
                </tr>`
            ).join('');
        });
}

function approve(id) {
    fetch(`/api/admin/approve/${id}`, { method: 'POST' })
        .then(loadPending);
}
