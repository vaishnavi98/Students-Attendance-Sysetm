alert("script.js loaded");

let currentId = null;

function addStudent() {
    const name = document.getElementById("name").value.trim();
    const age = document.getElementById("age").value;
    const present = document.getElementById("present").checked;
    const message = document.getElementById("message");

    if (name === "" || age === "" || age <= 0) {
        message.textContent = "Invalid input";
        message.style.color = "red";
        return;
    }

    const student = {
        name: name,
        age: Number(age),
    };

    if (currentId) {
        student.id = currentId;

        fetch("/students", {
            method: "PUT",
            headers: { "Content-Type": "application/json" },
            body: JSON.stringify(student)
        })
        .then(() => {
            message.textContent = "Student updated successfully!";
            message.style.color = "green";
            currentId = null;
            clearForm();
            loadStudents();
        });

    } else {
        fetch("/addstudents", {
            method: "POST",
            headers: { "Content-Type": "application/json" },
            body: JSON.stringify(student)
        })
        .then(res => {
            if (!res.ok) {
                throw new Error("Failed");
            }
        })
        .then(() => {
            message.textContent = "Student added successfully!";
            message.style.color = "green";
            clearForm();
            loadStudents();
        })
        .catch(() => {
            message.textContent = "Invalid input";
            message.style.color = "red";
        });
    }
}

function loadStudents() {
    fetch("/getstudents")
        .then(res => res.json())
        .then(data => {
            const table = document.getElementById("studentTable");
            table.innerHTML = "";

            data.forEach(s => {
                const row = document.createElement("tr");
                row.innerHTML = `
                    <td>${s.id}</td>
                    <td>${s.name}</td>
                    <td>${s.age}</td>
                    <td>
                        <button class="action-btn" onclick="editStudent(${s.id}, '${s.name}', ${s.age}, ${s.present})">Edit</button>
                        <button class="delete-btn" onclick="deleteStudent(${s.id})">Delete</button>
                    </td>
                `;
                table.appendChild(row);
            });
        });
}

function deleteStudent(id) {
    fetch(`/students/${id}`, { method: "DELETE" })
        .then(() => loadStudents());
}

function editStudent(id, name, age, present) {
    document.getElementById("name").value = name;
    document.getElementById("age").value = age;
    document.getElementById("present").checked = present;
    currentId = id;
}

function clearForm() {
    document.getElementById("name").value = "";
    document.getElementById("age").value = "";
    document.getElementById("present").checked = false;
}

window.onload = loadStudents;

