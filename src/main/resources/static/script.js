const API_URL = "/api/todos";

document.addEventListener("DOMContentLoaded", function () {
    fetchTodos();
});

function fetchTodos() {
    fetch(API_URL)
        .then(response => response.json())
        .then(data => {
            const todoList = document.getElementById("todoList");
            todoList.innerHTML = "";

            data.forEach(todo => {
                const li = document.createElement("li");

                if (todo.completed) {
                    li.classList.add("completed");
                }

                li.innerHTML = `
                    <div>
                        <strong>${todo.title}</strong><br>
                        ${todo.description}
                    </div>
                    <div>
                        <button onclick="toggleTodo('${todo.id}', ${todo.completed})">✔</button>
                        <button onclick="deleteTodo('${todo.id}')">❌</button>
                    </div>
                `;

                todoList.appendChild(li);
            });
        })
        .catch(error => console.error("Error:", error));
}

function addTodo() {
    const title = document.getElementById("title").value;
    const description = document.getElementById("description").value;

    fetch(API_URL, {
        method: "POST",
        headers: {
            "Content-Type": "application/json"
        },
        body: JSON.stringify({
            title: title,
            description: description,
            completed: false
        })
    })
        .then(() => {
            document.getElementById("title").value = "";
            document.getElementById("description").value = "";
            fetchTodos();
        })
        .catch(error => console.error("Error:", error));
}

function deleteTodo(id) {
    fetch(`${API_URL}/${id}`, {
        method: "DELETE"
    })
        .then(() => fetchTodos())
        .catch(error => console.error("Error:", error));
}

function toggleTodo(id, currentStatus) {
    fetch(`${API_URL}/${id}`)
        .then(response => response.json())
        .then(todo => {
            fetch(`${API_URL}/${id}`, {
                method: "PUT",
                headers: {
                    "Content-Type": "application/json"
                },
                body: JSON.stringify({
                    title: todo.title,
                    description: todo.description,
                    completed: !currentStatus
                })
            })
                .then(() => fetchTodos());
        })
        .catch(error => console.error("Error:", error));
}
