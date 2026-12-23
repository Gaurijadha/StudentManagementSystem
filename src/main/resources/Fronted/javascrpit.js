
const API = "http://localhost:8081/api/students";
const form = document.getElementById("studentForm");
const message = document.getElementById("message");
const studentTable = document.getElementById("studentTable");
form.addEventListener("submit", async function(event) {
    event.preventDefault();
    const student = {
        name: document.getElementById("name").value,
        rollno: document.getElementById("rollno").value,
        age: document.getElementById("age").value
    };
    try {
        const response = await fetch(API, {
            method: "POST",
            headers: {
                "Content-Type": "application/json"
            },
            body: JSON.stringify(student)
        });
        if (!response.ok) {
            throw new Error("Unable to add student");
        }
        const data = await response.json();
        message.textContent =
            "Student Added Successfully! Roll No: " + data.rollno;
        form.reset();
        loadStudents();
    } catch (error) {
        message.textContent = error.message;
        console.error(error);

    }
});

async function loadStudents() {
    try {

        const response = await fetch(API);

        if (!response.ok) {
            throw new Error("Unable to fetch students");
        }

        const students = await response.json();

        studentTable.innerHTML = "";

        students.forEach(student => {

            const row = document.createElement("tr");

            [student.rollno, student.name, student.age]
                .forEach(value => {

                    const cell = document.createElement("td");
                    cell.textContent = value ?? "";
                    row.appendChild(cell);

                });

            studentTable.appendChild(row);

        });

    } catch (error) {

        console.error(error);

    }
}

loadStudents();
